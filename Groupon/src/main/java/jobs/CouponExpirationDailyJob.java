package jobs;

import com.bnhap.groupon.beans.Coupon.Coupon;
import com.bnhap.groupon.beans.Coupon.CustomerCoupon;
import dao.Coupon.CouponDAO;
import dao.Coupon.CouponDAOImp;
import dao.CustomerCoupon.CustomerCouponDAO;
import dao.CustomerCoupon.CustomerCouponDAOImp;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class CouponExpirationDailyJob implements Runnable {

    private boolean quit = false;
    List<Coupon> expiredCoupons = null;
    private CouponDAO couponDAO = new CouponDAOImp();
    private CustomerCouponDAO customerCouponDAO = new CustomerCouponDAOImp();

    @Override
    public void run() {
        System.out.println("\n------------------------start CouponExpirationDailyJob----------------------------------");
        while (!quit) {
            try {
                expiredCoupons = couponDAO.getAllCoupon().stream()
                        .filter(coupon -> coupon.getEndDate().isBefore(LocalDate.now()))
                        .collect(Collectors.toList());
                for (Coupon coupon : expiredCoupons) {
                    System.out.println("\n------------------------action CouponExpirationDailyJob-----------------------");
                    System.out.println("Deleting an expired coupon by job :" + coupon.toString());
                    for (CustomerCoupon customerCoupon : customerCouponDAO.getCustomerCouponsByCoupon(coupon.getId())) {
                        customerCouponDAO.deleteCouponCustomerByCoupon(customerCoupon.getCustomerId(), customerCoupon.getCouponId());
                        System.out.println("\nCouponId deleted by job: " + customerCoupon.getCouponId());
                    }
                    couponDAO.deleteCoupon(coupon.getId());
                }
            } catch (Exception exception) {
                System.out.println(exception.getMessage());
                stop();
            }
            try {
                Thread.sleep(1000 * 5);
            } catch (InterruptedException var3) {
                Thread.currentThread().interrupt();
                var3.printStackTrace();
                stop();
            }
        }
    }

    public void stop() {
        System.out.println("\n------------------------stop CouponExpirationDailyJob----------------------------------");
        quit = true;
    }


}

package dao.Coupon;

import com.bnhap.groupon.beans.Coupon.Coupon;

import java.util.List;

public interface CouponDAO {

    void addCoupon(Coupon coupon);
    void updateCoupon(Coupon coupon);
    void deleteCoupon(int couponId);
    List<Coupon> getAllCoupon();
    List<Coupon> getAllCoupon(int companyId);
    Coupon getOneCoupon(int couponId);
    void addCouponPurchase(int customerId, int couponId);
    void deleteCouponPurchase(int customerId, int couponId);


}

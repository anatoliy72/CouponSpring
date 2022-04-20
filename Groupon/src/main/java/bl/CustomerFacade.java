package bl;

import com.bnhap.groupon.beans.Client.Customer;
import com.bnhap.groupon.beans.Coupon.Coupon;
import com.bnhap.groupon.beans.Enums.CategoryEnum;
import dao.Categories.CategoryGeneralException;
import dao.Coupon.*;
import dao.Customers.CustomerGeneralException;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class CustomerFacade extends ClientFacade {

    private int customerId;

    public int getCustomerId() {
        return customerId;
    }

    public CustomerFacade(String email, String password) throws InvalidRegisrationDataException, CustomerGeneralException {
        super(email, password);
        try {
            if (super.customersDAO.isCustomersExists(this.email, this.password)) {
                this.customerId = super.customersDAO.getCustomerIdByEmailAndPassword(email, password);
                System.out.println(String.format("CustomerFacade --> customerId is %d", customerId));
            } else {
                throw new InvalidRegisrationDataException("Invalid Email Or Password");
            }
        } catch (InvalidRegisrationDataException invalidRegisrationDataException) {
            throw invalidRegisrationDataException;
        } catch (Exception ex) {
            throw new CustomerGeneralException(ex.getMessage());
        }
    }

    public void purchaseCoupon(Coupon coupon) throws CouponDuplicateException, CouponAmountZeroException, CouponExpiredException, CouponGeneralException {
        System.out.println("CustomerFacade ---> purchaseCoupon --> start param: " + coupon.toString());
        try {
            if (super.customerCouponDAO.isCouponExists(customerId, coupon.getId())) {
                throw new CouponDuplicateException(String.format("CouponId %d already purchased.", coupon.getId()));
            } else if (coupon.getAmount() == 0) {
                throw new CouponAmountZeroException("Coupon amounts is zero.");
            } else if (coupon.getEndDate().isBefore(LocalDate.now())) {
                throw new CouponExpiredException(String.format("Date of coupon expired - %s.", coupon.getEndDate().toString()));
            }
            coupon.setAmount(coupon.getAmount() - 1);
            super.couponDAO.updateCoupon(coupon);
            super.customerCouponDAO.addCustomerCoupon(customerId, coupon.getId());
        } catch (CouponDuplicateException couponDuplicateException) {
            throw new CouponDuplicateException(couponDuplicateException.getMessage());
        } catch (Exception ex) {
            throw new CouponGeneralException(ex.getMessage());
        }
    }

    public List<Coupon> getCustomerCoupon() {
        System.out.println("CustomerFacade ---> getCustomerCoupon --> start");
        List<Coupon> couponList = null;
        try {
            couponList = super.couponDAO.getAllCouponByCustomerId(customerId);
        } catch (CouponNotFoundException couponNotFoundException) {
            System.out.println(couponNotFoundException.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return couponList;
    }

    public List<Coupon> getCustomerCoupon(CategoryEnum category) throws CategoryGeneralException {
        System.out.println("CustomerFacade ---> getCustomerCoupon --> category: " + category.toString());
        List<Coupon> couponList = null;

        int categoryId = categoryDAO.getCategoryId(category.name());
        try {
            couponList = super.couponDAO.getAllCouponByCustomerId(customerId)
                    .stream()
                    .filter(coupon -> coupon.getCategoryId() == categoryId)
                    .collect(Collectors.toList());
        } catch (CouponNotFoundException couponNotFoundException) {
            System.out.println(couponNotFoundException.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return couponList;
    }

    public List<Coupon> getCustomerCoupon(double maxPrice) {
        System.out.println("CustomerFacade ---> getCustomerCoupon --> maxPrice: " + maxPrice);
        List<Coupon> couponList = null;
        try {
            couponList = super.couponDAO.getAllCouponByCustomerId(customerId)
                    .stream()
                    .filter(coupon -> coupon.getPrice() <= maxPrice)
                    .collect(Collectors.toList());
        } catch (CouponNotFoundException couponNotFoundException) {
            System.out.println(couponNotFoundException.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return couponList;
    }

    public Customer getCustomerDetails() throws CustomerGeneralException {
        Customer customer = null;
        //System.out.println("CustomerFacade ---> getCustomerDetails --> start");
        try {
            customer = super.customersDAO.getOneCustomer(customerId);
        } catch (Exception e) {
            throw new CustomerGeneralException(e.getMessage());
        }
        return customer;
    }


}

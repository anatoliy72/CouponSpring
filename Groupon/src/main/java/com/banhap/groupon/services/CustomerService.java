package com.banhap.groupon.services;

import com.banhap.groupon.beans.Client.Customer;
import com.banhap.groupon.beans.Coupon.Coupon;
import com.banhap.groupon.beans.Enums.Category;
import com.banhap.groupon.exceptions.GrouponGenerateException;

import java.util.List;
import java.util.Optional;

public interface CustomerService {

    void purchaseCoupon(Coupon coupon) throws GrouponGenerateException;
    List<Coupon> getCustomerCoupon();
    List<Coupon> getCustomerCoupon(Category category);
    List<Coupon> getCustomerCoupon(double maxPrice);
    Optional<Customer> getCustomerDetails();

}

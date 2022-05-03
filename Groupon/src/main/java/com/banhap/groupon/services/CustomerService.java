package com.banhap.groupon.services;

import com.banhap.groupon.beans.Client.Customer;
import com.banhap.groupon.beans.Coupon.Coupon;
import com.banhap.groupon.beans.Enums.Category;
import com.banhap.groupon.exceptions.GrouponGenerateException;

import java.util.List;
import java.util.Optional;

public interface CustomerService {

    void purchaseCoupon(int customerId, Coupon coupon) throws GrouponGenerateException;
    List<Coupon> getCustomerCoupon(int customerId);
    List<Coupon> getCustomerCoupon(int customerId, Category category);
    List<Coupon> getCustomerCoupon(int customerId, double maxPrice);
    Optional<Customer> getCustomerDetails(int customerId) throws GrouponGenerateException;
    boolean existsByEmailAndPassword(String email, String password);

}

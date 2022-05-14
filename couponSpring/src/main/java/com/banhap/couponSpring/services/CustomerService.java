package com.banhap.couponSpring.services;

import com.banhap.couponSpring.beans.Client.Client;
import com.banhap.couponSpring.model.Customer;
import com.banhap.couponSpring.beans.Coupon.Coupon;
import com.banhap.couponSpring.enums.CategoryEnum;
import com.banhap.couponSpring.exception.CouponGenerateException;

import java.util.List;
import java.util.Optional;

public interface CustomerService {

    void purchaseCoupon(int customerId, Coupon coupon) throws CouponGenerateException;
    List<Coupon> getCustomerCoupon(int customerId) throws CouponGenerateException;
    List<Coupon> getCustomerCoupon(int customerId, CategoryEnum category) throws CouponGenerateException;
    List<Coupon> getCustomerCoupon(int customerId, double maxPrice) throws CouponGenerateException;
    Optional<Customer> getCustomerDetails(int customerId) throws CouponGenerateException;
    boolean existsByEmailAndPassword(String email, String password);
    Optional<Customer> login(String email, String password) throws CouponGenerateException;
}

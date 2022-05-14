package com.banhap.couponSpring.services;

import com.banhap.couponSpring.enums.CategoryEnum;
import com.banhap.couponSpring.model.Company;
import com.banhap.couponSpring.beans.Coupon.Coupon;
import com.banhap.couponSpring.exception.CouponGenerateException;


import java.util.List;
import java.util.Optional;

public interface CompanyService {

    void addCoupon(int companyId, Coupon coupon) throws CouponGenerateException;
    void updateCoupon(int companyId, Coupon coupon) throws CouponGenerateException;
    void deleteCoupon(int companyId, int couponId) throws CouponGenerateException;
    List<Coupon> getCompanyCoupons(int companyId) throws CouponGenerateException;
    List<Coupon> getCompanyCouponsByCategory(int companyId, CategoryEnum category) throws CouponGenerateException;
    List<Coupon> getCompanyCouponsByPrice(int companyId, double maxPrice) throws CouponGenerateException;
    Optional<Company> getCompanyDetails(int companyId);
    boolean existsByEmailAndPassword(String email, String password);

    Optional<Company> login(String email, String password) throws CouponGenerateException;
}

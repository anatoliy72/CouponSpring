package com.banhap.groupon.services;

import com.banhap.groupon.beans.Client.Company;
import com.banhap.groupon.beans.Coupon.Coupon;
import com.banhap.groupon.beans.Enums.Category;
import com.banhap.groupon.exceptions.GrouponGenerateException;

import java.util.List;
import java.util.Optional;

public interface CompanyService {

    void addCoupon(int companyId, Coupon coupon) throws GrouponGenerateException;
    void updateCoupon(int companyId, Coupon coupon);
    void deleteCoupon(int couponId);
    List<Coupon> getCompanyCoupons(int companyId);
    List<Coupon> getCompanyCouponsByCategory(int companyId, Category category);
    List<Coupon> getCompanyCouponsByPrice(int companyId, double maxPrice);
    Optional<Company> getCompanyDetails(int companyId);
    boolean existsByEmailAndPassword(String email, String password);
}

package com.banhap.groupon.services;

import com.banhap.groupon.beans.Client.Company;
import com.banhap.groupon.beans.Coupon.Coupon;
import com.banhap.groupon.beans.Enums.Category;
import com.banhap.groupon.exceptions.GrouponGenerateException;

import java.util.List;
import java.util.Optional;

public interface CompanyService {

    void addCoupon(Coupon coupon) throws GrouponGenerateException;
    void updateCoupon(Coupon coupon);
    void deleteCoupon(int couponId);
    List<Coupon> getCompanyCoupons();
    List<Coupon> getCompanyCouponsByCategory(Category category);
    List<Coupon> getCompanyCoupons(double maxPrice);
    Optional<Company> getCompanyDetails();
}

package com.banhap.couponSpring.controllers;

import com.banhap.couponSpring.beans.Coupon.Coupon;
import com.banhap.couponSpring.enums.CategoryEnum;
import com.banhap.couponSpring.exception.CouponGenerateException;
import com.banhap.couponSpring.services.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/company")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;

    @GetMapping("/getAllCoupons")
    @ResponseStatus(HttpStatus.OK)
    public List<Coupon> getAllCoupons(@RequestParam("companyId") int companyId) throws CouponGenerateException {
        return companyService.getCompanyCoupons(companyId);
    }

    @GetMapping("/getCouponsByCategory")
    @ResponseStatus(HttpStatus.OK)
    public List<Coupon> getCouponByCategory(@RequestParam("companyId") int companyId, @RequestParam("categoryName") String categoryName) throws CouponGenerateException {

        return companyService.getCompanyCouponsByCategory(companyId, CategoryEnum.valueOf(categoryName));
    }
    @GetMapping("/getCouponsByPrice")
    @ResponseStatus(HttpStatus.OK)
    public List<Coupon> getCouponByPrice(@RequestParam("companyId") int companyId, @RequestParam("price") double maxPrice) throws CouponGenerateException {
        return companyService.getCompanyCouponsByPrice(companyId, maxPrice);
    }

    @PutMapping("/updateCoupon")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateCoupon(@RequestParam("companyId") int companyId, @RequestBody Coupon coupon) throws CouponGenerateException {
        companyService.updateCoupon(companyId, coupon);
    }

    @DeleteMapping("/deleteCoupon")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCoupon(@RequestParam("companyId") int companyId, @RequestParam("couponId") int couponId) throws CouponGenerateException {
        companyService.deleteCoupon(companyId, couponId);
    }

}

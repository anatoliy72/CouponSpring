package com.banhap.couponSpring.controllers;

import com.banhap.couponSpring.model.Customer;
import com.banhap.couponSpring.beans.Coupon.Coupon;
import com.banhap.couponSpring.enums.CategoryEnum;
import com.banhap.couponSpring.exception.CouponGenerateException;
import com.banhap.couponSpring.services.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import validator.CustomerValidator;

import java.util.List;

@RestController
@RequestMapping("api/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping("/getDetails")
    @ResponseStatus(HttpStatus.OK)
    public Customer getCustomer(@RequestParam("customerId") int customerId) throws CouponGenerateException {
        return customerService.getCustomerDetails(customerId).get();
    }

    @GetMapping("/getCustomerCoupons")
    @ResponseStatus(HttpStatus.OK)
    public List<Coupon> getCoupons(@RequestParam("customerId") int customerId) throws CouponGenerateException {
        return customerService.getCustomerCoupon(customerId);

    }

    @GetMapping("/getCustomerCouponsByPrice")
    @ResponseStatus(HttpStatus.OK)
    public List<Coupon> getCoupons(@RequestParam("customerId") int customerId, @RequestParam("price") double price) throws CouponGenerateException {
        return customerService.getCustomerCoupon(customerId, price);
    }

    @GetMapping("/getCustomerCouponsByCategory")
    @ResponseStatus(HttpStatus.OK)
    public List<Coupon> getCoupons(@RequestParam("customerId") int customerId, @RequestParam("categoryName") String categoryName) throws CouponGenerateException {
        return customerService.getCustomerCoupon(customerId, CategoryEnum.valueOf(categoryName.toUpperCase()));
    }

    @GetMapping("purchaseCoupon")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void purchaseCoupon (@RequestParam("customerId") int customerId, @RequestBody Coupon coupon) throws CouponGenerateException {
        customerService.purchaseCoupon(customerId, coupon);
    }



}

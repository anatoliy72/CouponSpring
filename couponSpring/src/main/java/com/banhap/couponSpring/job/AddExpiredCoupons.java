package com.banhap.couponSpring.job;


import com.banhap.couponSpring.beans.Coupon.Coupon;
import com.banhap.couponSpring.enums.CategoryEnum;
import com.banhap.couponSpring.exception.CouponGenerateException;
import com.banhap.couponSpring.repository.CompanyRepository;
import com.banhap.couponSpring.repository.CouponRepository;
import com.banhap.couponSpring.services.CompanyService;
import com.banhap.couponSpring.services.CompanyServiceImp;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;

@Component
@RequiredArgsConstructor
@Order(2)

public class AddExpiredCoupons {

    private final CompanyService companyService;

    @Scheduled(fixedRate = 1000+60*60)

    public void run() throws CouponGenerateException {

        Coupon couponExpired = Coupon.builder()
                .description("couponExpired")
                .companyId(2)
                .image("image")
                .category(CategoryEnum.FOOD)
                .startDate(LocalDate.of(2020, 04, 29))
                .endDate(LocalDate.of(2021, 04, 29))
                .amount(2)
                .price(150)
                .title("title1 " + LocalTime.now()).build();

        System.out.println("Add expired coupon" + couponExpired);
        companyService.addCoupon(2, couponExpired);

    }
}

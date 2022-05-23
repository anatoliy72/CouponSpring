package com.banhap.couponSpring.job;

import com.banhap.couponSpring.repository.CouponRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Order(1)
public class RemoveExpiredCoupons {


    private final CouponRepository couponRepository;

    //@Scheduled(fixedRate = 1000+60*60*24)
    @Scheduled(fixedRate = 1000+60*60)

    public void run(){
        System.out.println("Start delete expired coupons");
        couponRepository.deleteExpiredCoupons();
    }
}

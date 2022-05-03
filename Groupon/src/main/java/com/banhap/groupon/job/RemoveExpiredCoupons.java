package com.banhap.groupon.job;

import com.banhap.groupon.repos.CouponRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class RemoveExpiredCoupons {
    @Autowired
    private CouponRepository couponRepository;

    //@Scheduled(fixedRate = 1000+60*60*24)
    @Scheduled(fixedRate = 1000+60*60)
    public void run(){
        System.out.println("Start delete expired coupons");

        couponRepository.deleteExpiredCoupons();
    }
}

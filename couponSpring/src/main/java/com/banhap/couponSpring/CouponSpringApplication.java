package com.banhap.couponSpring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@ComponentScan(basePackages = { "com.banhap.couponSpring" }, excludeFilters = @ComponentScan.Filter(type = FilterType.ASPECTJ, pattern = "com.banhap.couponSpring.clr.off.*"))
public class CouponSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(CouponSpringApplication.class, args);
	}

}

package com.banhap.couponSpring.clr.off;

import com.banhap.couponSpring.model.Company;
import com.banhap.couponSpring.repository.CompanyRepository;
import com.banhap.couponSpring.repository.CouponRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class Init implements CommandLineRunner  {

    @Autowired
    CompanyRepository companyRepository;
    @Autowired
    CouponRepository couponRepository;
    @Override
    public void run(String... args) throws Exception {

        Company company1 = Company.builder().name("company1").email("company1@gmail.com").password("password1").build();
        Company company2 = Company.builder().name("company2").email("company2@gmail.com").password("password2").build();
        Company company3 = Company.builder().name("company3").email("company3@gmail.com").password("password3").build();
        Company company4 = Company.builder().name("company4").email("company4@gmail.com").password("password4").build();

        companyRepository.save(company1);
        companyRepository.save(company2);
        companyRepository.save(company3);
        companyRepository.save(company4);

    }
}

package com.banhap.groupon.clr;

import com.banhap.groupon.beans.Client.Company;
import com.banhap.groupon.beans.Client.Customer;
import com.banhap.groupon.beans.Coupon.Coupon;
import com.banhap.groupon.beans.Enums.Category;
import com.banhap.groupon.repos.CompanyRepository;
import com.banhap.groupon.repos.CouponRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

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

//        Coupon coupon1 = Coupon.builder()
//                .description("coupon1")
//                .company(company1)
//                .image("image")
//                .category(Category.FOOD)
//                .startDate(LocalDate.of(2022, 04, 29))
//                .endDate(LocalDate.of(2023, 04, 29))
//                .amount(2)
//                .price(150)
//                .title("title").build();
//        Coupon coupon2 = Coupon.builder()
//                .description("coupon2")
//                .company(company1)
//                .image("image")
//                .category(Category.ELECTRICITY)
//                .startDate(LocalDate.of(2022, 04, 29))
//                .endDate(LocalDate.of(2023, 04, 29))
//                .amount(2)
//                .price(30)
//                .title("title").build();
//        Coupon couponRest = Coupon.builder()
//                .description("couponRest")
//                .company(company2)
//                .image("image")
//                .category(Category.RESTAURANTS)
//                .startDate(LocalDate.of(2022, 04, 29))
//                .endDate(LocalDate.of(2023, 04, 29))
//                .amount(1)
//                .price(30)
//                .title("title").build();
//        Coupon coupon4 = Coupon.builder()
//                .description("coupon4")
//                .company(company2)
//                .image("image")
//                .category(Category.FOOD)
//                .startDate(LocalDate.of(2022, 04, 29))
//                .endDate(LocalDate.of(2023, 04, 29))
//                .amount(2)
//                .price(150)
//                .title("title").build();
//
//        couponRepository.save(coupon1);
//        couponRepository.save(coupon2);
//        couponRepository.save(couponRest);
//        couponRepository.save(coupon4);

        //couponRepository.findByCompanyIdAndCategory(company1.getId(),Category.FOOD).forEach(System.out::println);
        //couponRepository.findByCompanyIdAndAmountLessThanEqual(company1.getId(),120).forEach(System.out::println);




    }
}

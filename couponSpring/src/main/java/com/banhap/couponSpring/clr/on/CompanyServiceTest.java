package com.banhap.couponSpring.clr.on;

import com.banhap.couponSpring.model.Company;
import com.banhap.couponSpring.beans.Coupon.Coupon;
import com.banhap.couponSpring.exception.CouponGenerateException;
import com.banhap.couponSpring.security.ClientTypeEnum;
import com.banhap.couponSpring.security.LoginManager;
import com.banhap.couponSpring.services.AdminService;
import com.banhap.couponSpring.services.CompanyServiceImp;
import com.banhap.couponSpring.enums.CategoryEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Component
@Order(3)
public class CompanyServiceTest implements CommandLineRunner {

    @Autowired
    private CompanyServiceImp companyService;
    @Autowired
    private AdminService adminService;
    @Autowired
    private LoginManager loginManager;
    int companyId = 0;

    @Override
    public void run(String... args) throws Exception {

        companyId = 2;
        System.out.println("\n------------------------------ error company login--------------------------");
        try{
            companyService = (CompanyServiceImp) loginManager.login("notFound@gmail.com","password2", ClientTypeEnum.COMPANY);
        }catch (CouponGenerateException exception){
            System.out.println(exception.getMessage());
        }

        companyService = (CompanyServiceImp) loginManager.login("company2@gmail.com","password2", ClientTypeEnum.COMPANY);


        //companyService.setCompanyId(2);
        System.out.println("\n------------------------------ Get company 2 details  -------------------------");
        Optional<Company> company2 = companyService.getCompanyDetails(companyId);
        System.out.println(company2.get());

        Coupon coupon1 = Coupon.builder()
                .description("coupon1")
                .companyId(company2.get().getId())
                .image("image")
                .category(CategoryEnum.FOOD)
                .startDate(LocalDate.of(2022, 04, 29))
                .endDate(LocalDate.of(2023, 04, 29))
                .amount(2)
                .price(150)
                .title("title1").build();

        Coupon coupon2 = Coupon.builder()
                .description("coupon2")
                .companyId(company2.get().getId())
                .image("image")
                .category(CategoryEnum.ELECTRICITY)
                .startDate(LocalDate.of(2022, 04, 29))
                .endDate(LocalDate.of(2023, 04, 29))
                .amount(2)
                .price(30)
                .title("titleCompany2").build();

        Coupon coupon5 = Coupon.builder()
                .description("coupon3")
                .companyId(company2.get().getId())
                .image("image")
                .category(CategoryEnum.VACATIONS)
                .startDate(LocalDate.of(2022, 04, 29))
                .endDate(LocalDate.of(2023, 04, 29))
                .amount(10)
                .price(150)
                .title("couponVacation").build();

        System.out.println("\n------------------------------ Add company's coupon  -------------------------");
        System.out.println(coupon1);
        companyService.addCoupon(companyId,coupon1);
        System.out.println(coupon2);
        companyService.addCoupon(companyId,coupon2);
        System.out.println(coupon5);
        companyService.addCoupon(companyId,coupon5);

        PrintCompanyInfo(companyId);


        System.out.println("\n------------------------------ Add already existing company's coupon  ------------");
        try{
            System.out.println(coupon1);
            companyService.addCoupon(companyId,coupon1);
        }catch (CouponGenerateException exception){
            System.out.println(exception.getMessage());
        }

        System.out.println("\n------------------------------ Get coupon by FOOD category------------");
        List<Coupon> foodCoupon = companyService.getCompanyCouponsByCategory(companyId,CategoryEnum.FOOD);
        foodCoupon.forEach(System.out::println);

        System.out.println("\n--------------------Set food coupon expired date 2021-01-01 ------------");
        Coupon couponToUpdate = foodCoupon.stream().findFirst().get();
        System.out.println(couponToUpdate);
        couponToUpdate.setEndDate(LocalDate.of(2021, 01, 1));
        companyService.updateCoupon(companyId,couponToUpdate);

        System.out.println("\n------------------------------ Get all coupons company 2-----------------------");
        companyService.getCompanyCoupons(companyId).forEach(System.out::println);

        adminService.updateCompany(companyService.getCompanyDetails(companyId).get());

        companyId = 3;
        System.out.println("\n------------------------------ Get company 3 details  -------------------------");
        Optional<Company> company3 = companyService.getCompanyDetails(companyId);
        System.out.println(company3.get());

        Coupon coupon3 = Coupon.builder()
                .description("coupon3")
                .companyId(company3.get().getId())
                .image("image")
                .category(CategoryEnum.RESTAURANTS)
                .startDate(LocalDate.of(2022, 04, 29))
                .endDate(LocalDate.of(2023, 04, 29))
                .amount(1)
                .price(15)
                .title("title3").build();

        Coupon coupon4 = Coupon.builder()
                .description("coupon4")
                .companyId(company3.get().getId())
                .image("image")
                .category(CategoryEnum.VACATIONS)
                .startDate(LocalDate.of(2022, 04, 29))
                .endDate(LocalDate.of(2023, 04, 29))
                .amount(2)
                .price(150)
                .title("title4").build();

        Coupon couponCompany2 = Coupon.builder()
                .description("titleCompany2")
                .companyId(company3.get().getId())
                .image("image")
                .category(CategoryEnum.ELECTRICITY)
                .startDate(LocalDate.of(2022, 04, 29))
                .endDate(LocalDate.of(2023, 04, 29))
                .amount(2)
                .price(150)
                .title("titleCompany2").build();

        System.out.println("\n------------------------------ Add company3's coupon  -------------------------");
        System.out.println(coupon3);
        companyService.addCoupon(companyId, coupon3);
        System.out.println(coupon4);
        companyService.addCoupon(companyId, coupon4);

        companyId = 2;
        System.out.println("\n------------------------------ Get all company coupons-company id = 2-----------");
        List<Coupon> companyCoupons = companyService.getCompanyCoupons(companyId);
        companyCoupons.forEach(System.out::println);
        System.out.println("\n------------------------------ Get all company coupons-company less than price <= 100---");
        List<Coupon> couponsByPrice = companyService.getCompanyCouponsByPrice(companyId, 100);
        couponsByPrice.forEach(System.out::println);
        System.out.println("\n------------------------------ Update amount and price---------");
        couponsByPrice.stream().forEach(coupon -> coupon.setAmount(5));
        System.out.println("\n------------------------------ Update amount to 5---------");
        couponsByPrice.stream().forEach(coupon -> coupon.setPrice(20));
        System.out.println("\n------------------------------ Update price to 20---------");
        couponsByPrice.stream().forEach(coupon -> {
            try {
                coupon.setPrice(20);
                companyService.updateCoupon(companyId,coupon);
            } catch (CouponGenerateException e) {
                e.printStackTrace();
            }
        });

        companyId = 3;
        System.out.println("\n------------------------------ ADD COUPON WITH SAME TITLE----------");
        companyService.addCoupon(companyId, couponCompany2);
        List<Coupon> electricityCouponList = companyService.getCompanyCouponsByCategory(companyId, CategoryEnum.ELECTRICITY);

        System.out.println("\n------------------------------ coupon added-------------------------");
        electricityCouponList.forEach(System.out::println);
        System.out.println("\n------------------------------ Get all coupons company 3-----------------------");
        companyService.getCompanyCoupons(companyId).forEach(System.out::println);
        System.out.println("\n------------------------------ delete electricity coupon ---------");
        electricityCouponList.forEach(coupon -> {
            try {
                companyService.deleteCoupon(companyId, coupon.getId());
            } catch (CouponGenerateException e) {
                e.printStackTrace();
            }
        });

        System.out.println("\n------------------------------ Get all coupons company 3-----------------------");
        companyService.getCompanyCoupons(companyId).forEach(System.out::println);
        PrintCompanyInfo(companyId);
    }

    private void PrintCompanyInfo(int companyId) {
        Optional<Company> company;
        System.out.println("\n------------------------------ Get company details after purchases------");
        company = Optional.of(companyService.getCompanyDetails(companyId).get());
        System.out.println(company.get());
        company.get().getCoupons().forEach(System.out::println);
    }
}

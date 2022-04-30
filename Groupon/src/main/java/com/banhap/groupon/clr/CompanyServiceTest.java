package com.banhap.groupon.clr;

import com.banhap.groupon.beans.Client.Company;
import com.banhap.groupon.beans.Coupon.Coupon;
import com.banhap.groupon.beans.Enums.Category;
import com.banhap.groupon.exceptions.GrouponGenerateException;
import com.banhap.groupon.repos.CompanyRepository;
import com.banhap.groupon.services.AdminServiceImp;
import com.banhap.groupon.services.CompanyService;
import com.banhap.groupon.services.CompanyServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Primary;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Component
@Order(3)
public class CompanyServiceTest implements CommandLineRunner {

    @Autowired
    CompanyServiceImp companyService;
    @Autowired
    AdminServiceImp adminServiceImp;

    @Override
    public void run(String... args) throws Exception {

        companyService.setCompanyId(2);
        System.out.println("\n------------------------------ Get company 2 details  -------------------------");

        Optional<Company> company2 = companyService.getCompanyDetails();
        System.out.println(company2.get());

        Coupon coupon1 = Coupon.builder()
                .description("coupon1")
                .company(company2.get())
                .image("image")
                .category(Category.FOOD)
                .startDate(LocalDate.of(2022, 04, 29))
                .endDate(LocalDate.of(2023, 04, 29))
                .amount(2)
                .price(150)
                .title("title1").build();

        Coupon coupon2 = Coupon.builder()
                .description("coupon2")
                .company(company2.get())
                .image("image")
                .category(Category.ELECTRICITY)
                .startDate(LocalDate.of(2022, 04, 29))
                .endDate(LocalDate.of(2023, 04, 29))
                .amount(2)
                .price(30)
                .title("titleCompany2").build();

        Coupon coupon5 = Coupon.builder()
                .description("coupon3")
                .company(company2.get())
                .image("image")
                .category(Category.VACATIONS)
                .startDate(LocalDate.of(2022, 04, 29))
                .endDate(LocalDate.of(2023, 04, 29))
                .amount(10)
                .price(150)
                .title("couponVacation").build();

        System.out.println("\n------------------------------ Add company's coupon  -------------------------");
        System.out.println(coupon1);
        companyService.addCoupon(coupon1);
        System.out.println(coupon2);
        companyService.addCoupon(coupon2);
        System.out.println(coupon5);
        companyService.addCoupon(coupon5);

        System.out.println("\n------------------------------ Add already existing company's coupon  ------------");
        try{
            System.out.println(coupon1);
            companyService.addCoupon(coupon1);
        }catch (GrouponGenerateException exception){
            System.out.println(exception.getMessage());
        }

        System.out.println("\n------------------------------ Get coupon by FOOD category------------");
        List<Coupon> foodCoupon = companyService.getCompanyCouponsByCategory(Category.FOOD);
        foodCoupon.forEach(System.out::println);

        System.out.println("\n--------------------Set food coupon expired date 2021-01-01 ------------");
        Coupon couponToUpdate = foodCoupon.stream().findFirst().get();
        System.out.println(couponToUpdate);
        couponToUpdate.setEndDate(LocalDate.of(2021, 01, 1));
        companyService.updateCoupon(couponToUpdate);

        System.out.println("\n------------------------------ Get all coupons company 2-----------------------");
        companyService.getCompanyCoupons().forEach(System.out::println);

        adminServiceImp.updateCompany(companyService.getCompanyId(), companyService.getCompanyDetails().get());

        companyService.setCompanyId(3);
        System.out.println("\n------------------------------ Get company 3 details  -------------------------");
        Optional<Company> company3 = companyService.getCompanyDetails();
        System.out.println(company3.get());

        Coupon coupon3 = Coupon.builder()
                .description("coupon3")
                .company(company3.get())
                .image("image")
                .category(Category.RESTAURANTS)
                .startDate(LocalDate.of(2022, 04, 29))
                .endDate(LocalDate.of(2023, 04, 29))
                .amount(1)
                .price(15)
                .title("title3").build();

        Coupon coupon4 = Coupon.builder()
                .description("coupon4")
                .company(company3.get())
                .image("image")
                .category(Category.VACATIONS)
                .startDate(LocalDate.of(2022, 04, 29))
                .endDate(LocalDate.of(2023, 04, 29))
                .amount(2)
                .price(150)
                .title("title4").build();

        Coupon couponCompany2 = Coupon.builder()
                .description("titleCompany2")
                .company(company3.get())
                .image("image")
                .category(Category.ELECTRICITY)
                .startDate(LocalDate.of(2022, 04, 29))
                .endDate(LocalDate.of(2023, 04, 29))
                .amount(2)
                .price(150)
                .title("titleCompany2").build();

        System.out.println("\n------------------------------ Add company3's coupon  -------------------------");
        System.out.println(coupon3);
        companyService.addCoupon(coupon3);
        System.out.println(coupon4);
        companyService.addCoupon(coupon4);

        System.out.println("\n------------------------------ Get coupon by price = 15------------");
        List<Coupon> foodByPrice = companyService.getCompanyCoupons(15);
        foodByPrice.forEach(System.out::println);
        System.out.println("\n------------------------------ Update amount and price---------");
        foodByPrice.stream().forEach(coupon -> coupon.setAmount(5));
        System.out.println("\n------------------------------ Update amount to 5---------");
        foodByPrice.stream().forEach(coupon -> coupon.setPrice(20));
        System.out.println("\n------------------------------ Update price to 20---------");
        foodByPrice.stream().forEach(coupon -> companyService.updateCoupon(coupon));

        System.out.println("\n------------------------------ ADD COUPON WITH SAME TITLE----------");
        companyService.addCoupon(couponCompany2);
        List<Coupon> electricityCouponList = companyService.getCompanyCouponsByCategory(Category.ELECTRICITY);
        System.out.println("\n------------------------------ coupon added-------------------------");
        electricityCouponList.forEach(System.out::println);
        System.out.println("\n------------------------------ Get all coupons company 3-----------------------");
        companyService.getCompanyCoupons().forEach(System.out::println);
        System.out.println("\n------------------------------ delete electricity coupon ---------");
        electricityCouponList.forEach(coupon -> companyService.deleteCoupon(coupon.getId()));

        System.out.println("\n------------------------------ Get all coupons company 3-----------------------");
        companyService.getCompanyCoupons().forEach(System.out::println);



    }
}

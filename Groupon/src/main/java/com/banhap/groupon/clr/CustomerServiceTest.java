package com.banhap.groupon.clr;

import com.banhap.groupon.beans.Client.Customer;
import com.banhap.groupon.beans.Coupon.Coupon;
import com.banhap.groupon.beans.Enums.Category;
import com.banhap.groupon.services.CompanyService;
import com.banhap.groupon.services.CompanyServiceImp;
import com.banhap.groupon.services.CustomerService;
import com.banhap.groupon.services.CustomerServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@Order(4)
public class CustomerServiceTest implements CommandLineRunner {
    @Autowired
    CustomerServiceImp customerService;
    @Autowired
    CompanyServiceImp companyService;
    @Override
    public void run(String... args) throws Exception {

        companyService.setCompanyId(2);
        customerService.setCustomerId(1);
        System.out.println("\n------------------------------ customer 1---------------------");
        Optional<Customer> customer1 = customerService.getCustomerDetails();
        purchasedCoupons();
        companyService.setCompanyId(3);
        purchasedCoupons();
        System.out.println("\n------------------------------ gel all customer's coupon till price 30-----");
        customerService.getCustomerCoupon(30).forEach(System.out::println);
        System.out.println("\n------------------------------ gel all vacations customer's coupon --------");
        customerService.getCustomerCoupon(Category.VACATIONS).forEach(System.out::println);
        System.out.println("\n------------------------------ gel all customer's coupon---------------------");
        customerService.getCustomerCoupon().forEach(System.out::println);

//        customerService.setCustomerId(2);
//        Optional<Customer> customer2 = customerService.getCustomerDetails();
//        companyService.setCompanyId(2);
//        purchasedCoupons();
//        companyService.setCompanyId(3);
//        purchasedCoupons();

    }

    private void purchasedCoupons() {
        System.out.println("\n------------------------------ purchased company's coupons---------------------");
        companyService.getCompanyCoupons().forEach(System.out::println);
        for  (Coupon coupon: companyService.getCompanyCoupons()) {
            try{
                System.out.println("Coupon " + coupon);
                customerService.purchaseCoupon(coupon);
                System.out.println("Purchased!");
            }catch (Exception e){
                System.out.println("Error on purchasing!");
                System.out.println(e.getMessage());
            }
        }
    }


}

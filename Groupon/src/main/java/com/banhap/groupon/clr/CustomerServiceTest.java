package com.banhap.groupon.clr;

import com.banhap.groupon.beans.Client.Customer;
import com.banhap.groupon.beans.Coupon.Coupon;
import com.banhap.groupon.beans.Enums.Category;
import com.banhap.groupon.exceptions.GrouponGenerateException;
import com.banhap.groupon.security.ClientType;
import com.banhap.groupon.security.LoginManager;
import com.banhap.groupon.services.*;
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
    @Autowired
    LoginManager loginManager;

    @Autowired
    AdminService adminService;

    int customerId, companyId = 0;

    @Override
    public void run(String... args) throws Exception {

        customerId = 1;
        companyId = 2;
        System.out.println("\n------------------------------ error on customer login--------------------------");
        try{
            customerService = (CustomerServiceImp) loginManager.login("notFound@email.com","password1", ClientType.CUSTOMER);
        }catch (GrouponGenerateException exception){
            System.out.println(exception.getMessage());
        }
        customerService = (CustomerServiceImp) loginManager.login("customer1@email.com","password1", ClientType.CUSTOMER);

        System.out.println("\n------------------------------ customer 1---------------------");
        Optional<Customer> customer1 = customerService.getCustomerDetails(customerId);
        purchasedCoupons();
        companyId = 3;
        purchasedCoupons();
        System.out.println("\n------------------------------ gel all customer's coupon till price 30-----");
        customerService.getCustomerCoupon(customerId, 30).forEach(System.out::println);
        System.out.println("\n------------------------------ gel all vacations customer's coupon --------");
        customerService.getCustomerCoupon(customerId, Category.VACATIONS).forEach(System.out::println);
        System.out.println("\n------------------------------ gel all customer's coupon---------------------");
        customerService.getCustomerCoupon(customerId).forEach(System.out::println);

        adminService.deleteCompany(3);
//        customerService.setCustomerId(2);
//        Optional<Customer> customer2 = customerService.getCustomerDetails();
//        companyService.setCompanyId(2);
//        purchasedCoupons();
//        companyService.setCompanyId(3);
//        purchasedCoupons();

    }

    private void purchasedCoupons() {
        System.out.println("\n------------------------------ purchased company's coupons---------------------");
        companyService.getCompanyCoupons(companyId).forEach(System.out::println);
        for  (Coupon coupon: companyService.getCompanyCoupons(companyId)) {
            try{
                System.out.println("Coupon " + coupon);
                customerService.purchaseCoupon(customerId, coupon);
                System.out.println("Purchased!");
            }catch (Exception e){
                System.out.println("Error on purchasing!");
                System.out.println(e.getMessage());
            }
        }
    }


}

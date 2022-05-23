package com.banhap.couponSpring.clr.on;

import com.banhap.couponSpring.beans.Client.Client;
import com.banhap.couponSpring.model.Customer;
import com.banhap.couponSpring.beans.Coupon.Coupon;
import com.banhap.couponSpring.exception.CouponGenerateException;
import com.banhap.couponSpring.repository.CouponRepository;
import com.banhap.couponSpring.security.ClientTypeEnum;
import com.banhap.couponSpring.security.LoginManager;
import com.banhap.couponSpring.services.AdminService;
import com.banhap.couponSpring.services.CompanyServiceImp;
import com.banhap.couponSpring.services.CustomerServiceImp;
import com.banhap.couponSpring.enums.CategoryEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@Order(4)
public class CustomerServiceTest implements CommandLineRunner {
    @Autowired
    private CustomerServiceImp customerService;
    @Autowired
    private CompanyServiceImp companyService;

    @Autowired
    private LoginManager loginManager;

    @Autowired
    private AdminService adminService;

    int customerId, companyId = 0;

    @Override
    public void run(String... args) throws Exception {

        customerId = 1;
        companyId = 2;
        System.out.println("\n------------------------------ error on customer login--------------------------");
        try{
            customerService = (CustomerServiceImp) loginManager.login("notFound@email.com","password1", ClientTypeEnum.CUSTOMER);
        }catch (CouponGenerateException exception){
            System.out.println(exception.getMessage());
        }

        System.out.println("\n------------------------------ customer login---------------------");
        Optional<Customer> customer = customerService.login("customer1@email.com", "password1");
        System.out.println("\n------------------------------ customer id is " + customer.get().getId());
        System.out.println("\n------------------------------ customer login successfully---------------------");
        customerService = (CustomerServiceImp) loginManager.login("customer1@email.com","password1", ClientTypeEnum.CUSTOMER);

        System.out.println("\n------------------------------ customer 1---------------------");
        Optional<Customer> customer1 = customerService.getCustomerDetails(customerId);
        purchasedCoupons();
        companyId = 3;
        purchasedCoupons();
        System.out.println("\n------------------------------ gel all customer's coupon till price 30-----");
        customerService.getCustomerCoupon(customerId, 30).forEach(System.out::println);
        System.out.println("\n------------------------------ gel all vacations customer's coupon --------");
        customerService.getCustomerCoupon(customerId, CategoryEnum.VACATIONS).forEach(System.out::println);
        System.out.println("\n------------------------------ gel all customer's coupon---------------------");
        customerService.getCustomerCoupon(customerId).forEach(System.out::println);

        System.out.println("\n------------------deleting- customer " + customer1.get());
        customerId = customer1.get().getId();
        adminService.deleteCustomer(customer1.get());
        System.out.println("\n------------------------------ retrieve all customer's coupon---------------------");
        try{
            customerService.getCustomerCoupon(customerId).forEach(System.out::println);
        }catch (Exception e){
            System.out.println("\n---------------------------exception--- " + e.getMessage());
        }


    }

    private void purchasedCoupons() throws CouponGenerateException {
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

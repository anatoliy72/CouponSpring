package com.banhap.couponSpring.security;

import com.banhap.couponSpring.exception.ErrMessage;
import com.banhap.couponSpring.exception.CouponGenerateException;
import com.banhap.couponSpring.model.Company;
import com.banhap.couponSpring.model.Customer;
import com.banhap.couponSpring.services.AdminService;
import com.banhap.couponSpring.services.ClientService;
import com.banhap.couponSpring.services.CompanyService;
import com.banhap.couponSpring.services.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginManager {

    @Autowired
    private AdminService adminService;

    @Autowired
    private CompanyService companyService;

    @Autowired
    private CustomerService customerService;


    public ClientService login(String email, String password, ClientTypeEnum clientType)
            throws CouponGenerateException {

        System.out.println(String.format("LoginManager --> login params: email %s, password %s, clientType %s ", email, password, clientType.name()));

        if (clientType.equals(ClientTypeEnum.ADMINISTRATOR)) {
            System.out.println("LoginManager --> login creating AdminService");
            if (email.equals("admin@mail.com") && password.equals("admin")) {
                return (ClientService) adminService;
            }

        } else if (clientType.equals(ClientTypeEnum.CUSTOMER)) {

            System.out.println("LoginManager --> login creating CustomerService");
            String encodedPassword = customerService.getPasswordEncoder().encode(password);
            System.out.println("Password encoded " + encodedPassword);
            Customer customer = customerService.findByEmail(email).orElseThrow(() -> new CouponGenerateException(ErrMessage.ID_NOT_FOUND));

            if (!customerService.getPasswordEncoder().matches(password, customer.getPassword())) {
                throw new CouponGenerateException(ErrMessage.PASSWORD_IS_NOT_CORRECT);
            }
            System.out.println("Created customerService");
            return (ClientService) customerService;

        } else if (clientType.equals(ClientTypeEnum.COMPANY)) {
            System.out.println("LoginManager --> login creating CompanyService");
            String encodedPassword = companyService.getPasswordEncoder().encode(password);
            Company company = companyService.findByEmail(email).orElseThrow(() -> new CouponGenerateException(ErrMessage.ID_NOT_FOUND));

            if (!companyService.getPasswordEncoder().matches(password, company.getPassword())) {
                throw new CouponGenerateException(ErrMessage.ID_NOT_FOUND);
            }
            System.out.println("Created companyService");
            return (ClientService) companyService;
        }
        return null;
    }

}


package com.banhap.couponSpring.security;

import com.banhap.couponSpring.exception.ErrMessage;
import com.banhap.couponSpring.exception.CouponGenerateException;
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


    public ClientService login(String email, String password, ClientTypeEnum clientType) throws CouponGenerateException {

        System.out.println(String.format("LoginManager --> login params: email %s, password %s, clientType %s ", email, password, clientType.name()));

        if (clientType.equals(ClientTypeEnum.ADMINISTRATOR)) {
            System.out.println("LoginManager --> login creating AdminService");
            if (email.equals("admin@mail.com") && password.equals("admin")) {
                return (ClientService) adminService;
            }

        } else if (clientType.equals(ClientTypeEnum.CUSTOMER)) {
            System.out.println("LoginManager --> login creating CustomerService");

            if (!customerService.existsByEmailAndPassword(email, password)) {
                throw new CouponGenerateException(ErrMessage.ID_NOT_FOUND);
            }
            return (ClientService) customerService;

        } else if  (clientType.equals(ClientTypeEnum.COMPANY)) {
            System.out.println("LoginManager --> login creating CompanyService");
            if (!companyService.existsByEmailAndPassword(email, password)) {
                throw new CouponGenerateException(ErrMessage.ID_NOT_FOUND);
            }
            return (ClientService) companyService;
        }
        return null;
    }
}

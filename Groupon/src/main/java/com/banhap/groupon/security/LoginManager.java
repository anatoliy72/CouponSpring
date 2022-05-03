package com.banhap.groupon.security;

import com.banhap.groupon.exceptions.ErrMessage;
import com.banhap.groupon.exceptions.GrouponGenerateException;
import com.banhap.groupon.services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class LoginManager {
    @Autowired
    private AdminService adminService;

    @Autowired
    private CompanyService companyService;

    @Autowired
    private CustomerService customerService;


    public ClientService login(String email, String password, ClientType clientType) throws GrouponGenerateException {

        System.out.println(String.format("LoginManager --> login params: email %s, password %s, clientType %s ", email, password, clientType.name()));

        if (clientType.equals(ClientType.ADMINISTRATOR)) {
            System.out.println("LoginManager --> login creating AdminService");
            if (email.equals("admin@mail.com") && password.equals("admin")) {
                return (ClientService) adminService;
            }

        } else if (clientType.equals(ClientType.CUSTOMER)) {
            System.out.println("LoginManager --> login creating CustomerService");

            if (!customerService.existsByEmailAndPassword(email, password)) {
                throw new GrouponGenerateException(ErrMessage.ID_NOT_FOUND);
            }
            return (ClientService) customerService;

        } else if  (clientType.equals(ClientType.COMPANY)) {
            System.out.println("LoginManager --> login creating CompanyService");
            if (!companyService.existsByEmailAndPassword(email, password)) {
                throw new GrouponGenerateException(ErrMessage.ID_NOT_FOUND);
            }
            return (ClientService) companyService;
        }
        return null;
    }
}

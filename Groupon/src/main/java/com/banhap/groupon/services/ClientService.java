package com.banhap.groupon.services;

import com.banhap.groupon.repos.*;
import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public abstract class ClientService {

    @Autowired
    protected CategoryRepository categoryRepository;
    @Autowired
    protected CompanyRepository companyRepository;
    @Autowired
    protected CouponRepository couponRepository;
    @Autowired
    protected CustomerRepository customerRepository;

    String email, password = null;
}


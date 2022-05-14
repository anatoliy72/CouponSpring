package com.banhap.couponSpring.services;

import com.banhap.couponSpring.repository.CategoryRepository;
import com.banhap.couponSpring.repository.CompanyRepository;
import com.banhap.couponSpring.repository.CouponRepository;
import com.banhap.couponSpring.repository.CustomerRepository;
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


package com.banhap.groupon.services;

import com.banhap.groupon.repos.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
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


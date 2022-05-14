package com.banhap.couponSpring.services;


import com.banhap.couponSpring.model.Company;
import com.banhap.couponSpring.model.Customer;
import com.banhap.couponSpring.exception.CouponGenerateException;


import java.util.List;
import java.util.Optional;

public interface AdminService {

    void addCompany(Company company) throws CouponGenerateException;
    void updateCompany(Company company) throws CouponGenerateException;
    void deleteCompany(int companyId) throws CouponGenerateException;
    List<Company> getAllCompanies() throws CouponGenerateException;
    Optional<Company> getCompany(int companyId) throws CouponGenerateException;

    void addCustomer (Customer customer) throws CouponGenerateException;
    void updateCustomer(Customer customer) throws CouponGenerateException;
    void deleteCustomer(Customer customer) throws CouponGenerateException;
    List<Customer> getAllCustomers() throws CouponGenerateException;
    Optional<Customer> getOneCustomers(int customerId) throws CouponGenerateException;



}

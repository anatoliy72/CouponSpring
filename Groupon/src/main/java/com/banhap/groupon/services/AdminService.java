package com.banhap.groupon.services;

import com.banhap.groupon.beans.Client.Company;
import com.banhap.groupon.beans.Client.Customer;
import com.banhap.groupon.exceptions.GrouponGenerateException;

import java.util.List;
import java.util.Optional;

public interface AdminService {

    void addCompany(Company company) throws GrouponGenerateException;
    void updateCompany(int companyId, Company company) throws GrouponGenerateException;
    void deleteCompany(int companyId);
    List<Company> getAllCompanies();
    Optional<Company> getCompany(int companyId);

    void addCustomer (Customer customer) throws GrouponGenerateException;
    void updateCustomer(Customer customer) throws GrouponGenerateException;
    void deleteCustomer(Customer customer) throws GrouponGenerateException;
    List<Customer> getAllCustomers() throws GrouponGenerateException;
    Optional<Customer> getOneCustomers(int customerId) throws GrouponGenerateException;



}

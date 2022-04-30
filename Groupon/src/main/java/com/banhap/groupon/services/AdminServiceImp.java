package com.banhap.groupon.services;

import com.banhap.groupon.beans.Client.Company;
import com.banhap.groupon.beans.Client.Customer;
import com.banhap.groupon.exceptions.ErrMessage;
import com.banhap.groupon.exceptions.GrouponGenerateException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminServiceImp extends ClientService implements AdminService {
    @Override
    public void addCompany(Company company) throws GrouponGenerateException {
        System.out.println("AdminServiceImp ---> addCompany: " + company);
        if (this.companyRepository.existsByEmail(company.getEmail())) {
            throw new GrouponGenerateException(ErrMessage.EMAIL_ALREADY_EXISTS);
        }
        if (this.companyRepository.existsByName(company.getName())) {
            throw new GrouponGenerateException(ErrMessage.EMAIL_ALREADY_EXISTS);
        }
        this.companyRepository.save(company);
    }

    @Override
    public void updateCompany(int companyId, Company company) throws GrouponGenerateException {
        System.out.println("AdminServiceImp ---> updateCompany by companyId: " + companyId);
        if (!companyRepository.existsByIdAndName(company.getId(), company.getName())){
            // update company name not allowed
            throw new GrouponGenerateException(ErrMessage.UPDATE_COMPANY_NAME);
        }
        this.companyRepository.saveAndFlush(company);
    }

    @Override
    public void deleteCompany(int companyId) {
        System.out.println("AdminServiceImp ---> deleteCompany by companyId: " + companyId);
        try{
            this.customerRepository.deleteHistoryPurchasedCouponsByCompanyId(companyId);
            this.couponRepository.deleteCouponsByCompanyId(companyId);
        }catch (Exception exception){
        }
        this.companyRepository.deleteById(companyId);
    }

    @Override
    public List<Company> getAllCompanies() {
        System.out.println("AdminServiceImp ---> getAllCompanies");
        return this.companyRepository.findAll();
    }

    @Override
    public Optional<Company> getCompany(int companyId) {
        System.out.println("AdminServiceImp ---> getOneCompany by companyId: " + companyId);
        return this.companyRepository.findById(companyId);

    }

    @Override
    public void addCustomer(Customer customer) throws GrouponGenerateException {
        System.out.println("AdminServiceImp ---> addCustomer --> customer " + customer.toString());

        if (this.customerRepository.existsByEmail(customer.getEmail())){
            throw new GrouponGenerateException(ErrMessage.EMAIL_ALREADY_EXISTS);
        }
        this.customerRepository.save(customer);
    }

    @Override
    public void updateCustomer(Customer customer) throws GrouponGenerateException {
        System.out.println("AdminServiceImp ---> updateCustomer");
        if (!customerRepository.existsByIdAndEmail(customer.getId(), customer.getEmail())){
            throw new GrouponGenerateException(ErrMessage.ID_UPDATE);
        }
        try {
            this.customerRepository.saveAndFlush(customer);
        } catch (Exception exception) {
            throw new GrouponGenerateException(ErrMessage.GLOBAL_EXCEPTION);
        }
    }

    @Override
    public void deleteCustomer(Customer customer) throws GrouponGenerateException {
        System.out.println("AdminServiceImp ---> deleteCustomer " + customer);

        try{
            this.customerRepository.deleteHistoryPurchasedCouponsByCustomerId(customer.getId());
        }catch (Exception exception){}

        try{
            this.customerRepository.deleteById(customer.getId());
        }catch (Exception exception){
            throw new GrouponGenerateException(ErrMessage.GLOBAL_EXCEPTION);
        }
    }

    @Override
    public List<Customer> getAllCustomers() throws GrouponGenerateException {
        System.out.println("AdminServiceImp ---> getAllCustomers");
        try {
            return this.customerRepository.findAll();
        } catch (Exception ex) {
            throw new GrouponGenerateException(ErrMessage.valueOf(ex.getMessage()));
        }

    }

    @Override
    public Optional<Customer> getOneCustomers(int customerId) throws GrouponGenerateException {
        System.out.println("AdminServiceImp ---> getOneCustomers");
        try {
            return this.customerRepository.findById(customerId);
        } catch (Exception ex) {
            throw new GrouponGenerateException(ErrMessage.valueOf(ex.getMessage()));
        }

    }
}

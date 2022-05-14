package com.banhap.couponSpring.services;


import com.banhap.couponSpring.beans.Client.Client;
import com.banhap.couponSpring.model.Company;
import com.banhap.couponSpring.model.Customer;
import com.banhap.couponSpring.exception.ErrMessage;
import com.banhap.couponSpring.exception.CouponGenerateException;
import lombok.*;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@Data
@AllArgsConstructor
@Builder
public class AdminServiceImp extends ClientService implements AdminService {

    @Override
    public void addCompany(Company company) throws CouponGenerateException {
        System.out.println("AdminServiceImp ---> addCompany: " + company);
        if (this.companyRepository.existsByEmail(company.getEmail())) {
            throw new CouponGenerateException(ErrMessage.EMAIL_ALREADY_EXISTS);
        }
        if (this.companyRepository.existsByName(company.getName())) {
            throw new CouponGenerateException(ErrMessage.EMAIL_ALREADY_EXISTS);
        }
        this.companyRepository.save(company);
    }

    @Override
    public void updateCompany(Company company) throws CouponGenerateException {

        System.out.println("AdminServiceImp ---> updateCompany by companyId: " + company.getId());
        Optional<Company> companyDb =
                Optional.ofNullable(companyRepository.findByName(company.getName())
                        .orElseThrow(() -> new CouponGenerateException(ErrMessage.UPDATE_COMPANY_NAME)));

        if (companyDb.get().getId() != company.getId()){
            throw new CouponGenerateException(ErrMessage.ID_UPDATE);
        }
        this.companyRepository.saveAndFlush(company);
    }

    @Override
    public void deleteCompany(int companyId) throws CouponGenerateException {
        System.out.println("AdminServiceImp ---> deleteCompany by companyId: " + companyId);
        try{
            this.companyRepository.deleteHistoryPurchasedCouponsByCompanyId(companyId);
        }catch (Exception exception){
            System.out.println(exception);
        }

        try{
            this.companyRepository.deleteById(companyId);
        }catch (Exception e){
            System.out.println(e);
            throw new CouponGenerateException(ErrMessage.ID_NOT_FOUND);
        }
    }

    @Override
    public List<Company> getAllCompanies() throws CouponGenerateException {
        System.out.println("AdminServiceImp ---> getAllCompanies");

        try{
            return this.companyRepository.findAll();
        }catch (Exception e) {
            throw new CouponGenerateException(ErrMessage.GLOBAL_EXCEPTION);
        }
    }

    @Override
    public Optional<Company> getCompany(int companyId) throws CouponGenerateException {
        System.out.println("AdminServiceImp ---> getOneCompany by companyId: " + companyId);
        return Optional.ofNullable(this.companyRepository.findById(companyId)
                .orElseThrow(() -> new CouponGenerateException(ErrMessage.ID_NOT_FOUND)));
    }

    @Override
    public void addCustomer(Customer customer) throws CouponGenerateException {
        System.out.println("AdminServiceImp ---> addCustomer --> customer " + customer.toString());

        if (this.customerRepository.existsByEmail(customer.getEmail())){
            throw new CouponGenerateException(ErrMessage.EMAIL_ALREADY_EXISTS);
        }
        this.customerRepository.save(customer);
    }

    @Override
    public void updateCustomer(Customer customer) throws CouponGenerateException {

        System.out.println("AdminServiceImp ---> updateCustomer");

        Optional<Customer> customerDb =
                Optional.ofNullable(customerRepository.findByEmail(customer.getEmail())
                        .orElseThrow(() -> new CouponGenerateException(ErrMessage.ID_NOT_FOUND)));

        if (customerDb.get().getId() != customer.getId()){
            throw new CouponGenerateException(ErrMessage.ID_UPDATE);
        }

        try {
            this.customerRepository.saveAndFlush(customer);
        } catch (Exception exception) {
            throw new CouponGenerateException(ErrMessage.GLOBAL_EXCEPTION);
        }
    }

    @Override
    public void deleteCustomer(Customer customer) throws CouponGenerateException {
        System.out.println("AdminServiceImp ---> deleteCustomer " + customer);
        try{
            this.customerRepository.deleteHistoryPurchasedCouponsByCustomerId(customer.getId());
        }catch (Exception exception){
            System.out.println(exception.getMessage());
        }
        try{
            this.customerRepository.deleteById(customer.getId());
        }catch (Exception exception){
            throw new CouponGenerateException(ErrMessage.GLOBAL_EXCEPTION);
        }
    }
    @Override
    public List<Customer> getAllCustomers() throws CouponGenerateException {
        System.out.println("AdminServiceImp ---> getAllCustomers");
        try {
            return this.customerRepository.findAll();
        } catch (Exception ex) {
            throw new CouponGenerateException(ErrMessage.valueOf(ex.getMessage()));
        }
    }

    @Override
    public Optional<Customer> getOneCustomers(int customerId) throws CouponGenerateException {
        System.out.println("AdminServiceImp ---> getOneCustomers");
        return Optional.ofNullable(this.customerRepository
                .findById(customerId).orElseThrow(() -> new CouponGenerateException(ErrMessage.ID_NOT_FOUND)));
    }
}

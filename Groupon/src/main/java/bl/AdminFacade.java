package bl;

import com.bnhap.groupon.beans.Client.Company;
import com.bnhap.groupon.beans.Client.Customer;
import com.bnhap.groupon.beans.Coupon.Coupon;
import com.bnhap.groupon.beans.Coupon.CustomerCoupon;
import dao.Companies.CompanyGeneralException;
import dao.Companies.CompanyNotFoundException;
import dao.Customers.CustomerDuplicateException;
import dao.Customers.CustomerGeneralException;

import java.util.List;

public class AdminFacade extends ClientFacade {

    public AdminFacade(String email, String password) throws InvalidRegisrationDataException {
        super(email, password);
        if (!(this.email.equals("admin@admin.com") && this.password.equals("admin"))) {
            throw new InvalidRegisrationDataException("Invalid Email Or Password");
        }
    }

    public void addCompany(Company company) throws CompanyGeneralException {
        System.out.println("AdminFacade ---> addCompany");
        try {
            if (super.companiesDAO.isCompanyExistsByName(company.getName())) {
                throw new CompanyGeneralException(String.format("Company with name %s already exists", company.getName()));
            }
            if (super.companiesDAO.isCompanyExistsByEmail(company.getEmail())) {
                throw new CompanyGeneralException(String.format("Company with email %s already exists", company.getEmail()));
            }
            super.companiesDAO.addCompany(company);
        } catch (Exception ex) {
            throw new CompanyGeneralException(ex.getMessage());
        }
    }

    public void updateCompany(Company company) throws CompanyGeneralException {
        System.out.println("AdminFacade ---> updateCompany");
        try {
            super.companiesDAO.updateCompany(company);
        } catch (Exception ex) {
            throw new CompanyGeneralException(ex.getMessage());
        }
    }

    public void deleteCompany(int companyId) throws CompanyGeneralException {
        System.out.println("AdminFacade ---> deleteCompany");
        try {
            List<Coupon> couponList = super.couponDAO.getAllCouponByCompanyId(companyId);
            System.out.println("Company coupons: ");
            couponList.forEach(System.out::println);
            for (Coupon coupon : couponList) {
                List<CustomerCoupon> customerCouponList = super.customerCouponDAO.getCustomerCouponsByCoupon(coupon.getId());
                System.out.println("History buying company coupons: ");
                customerCouponList.forEach(System.out::println);
                for (CustomerCoupon customerCoupon : customerCouponList) {
                    try {
                        super.customerCouponDAO.deleteCouponCustomerByCoupon(customerCoupon.getCustomerId(), customerCoupon.getCouponId());
                        System.out.println("History Purchasing company coupons has been deleted");
                    } catch (Exception e) {
                        throw new CompanyGeneralException(e.getMessage());
                    }
                }
                super.couponDAO.deleteCoupon(coupon.getId());
                System.out.println(String.format("Company couponId %d has been deleted", coupon.getId()));
            }
            super.companiesDAO.deleteCompany(companyId);
        } catch (Exception ex) {
            throw new CompanyGeneralException(ex.getMessage());
        }
    }

    public List<Company> getAllCompanies() throws CompanyGeneralException {
        System.out.println("AdminFacade ---> getAllCompanies");
        return super.companiesDAO.getAllCompanies();
    }

    public Company getOneCompany(int companyId) throws CompanyNotFoundException {
        System.out.println("AdminFacade ---> getOneCompany by companyId: " + companyId);
        Company company = null;
        try {
            company = super.companiesDAO.getOneCompany(companyId);
        } catch (Exception ex) {
            new CompanyGeneralException(ex.getMessage());
        }
        return company;
    }

    public void addCustomer(Customer customer) throws CustomerGeneralException, CustomerDuplicateException {
        System.out.println("AdminFacade ---> addCustomer --> customer " + customer.toString());
        try {
            super.customersDAO.checkCustomerEmail(customer.getEmail());
            super.customersDAO.addCustomer(customer);
        } catch (CustomerDuplicateException ex) {
            throw ex;
        } catch (Exception ex1) {
            throw new CustomerGeneralException(ex1.getMessage());
        }
    }

    public void updateCustomer(Customer customer) throws CustomerGeneralException {
        System.out.println("AdminFacade ---> updateCustomer");
        try {
            super.customersDAO.updateCustomer(customer);
        } catch (Exception ex) {
            throw new CustomerGeneralException(ex.getMessage());
        }
    }

    public void deleteCustomer(Customer customer) throws CustomerGeneralException {
        System.out.println("AdminFacade ---> deleteCustomer --> start " + customer.toString());
        try {
            super.customerCouponDAO.deleteCouponCustomerByCustomer(customer.getId());
            System.out.println(String.format("History buying by customerId %d has been deleted.", customer.getId()));
            super.customersDAO.deleteCustomer(customer);
        } catch (Exception ex) {
            throw new CustomerGeneralException(ex.getMessage());
        }
    }

    public List<Customer> getAllCustomers() throws CustomerGeneralException {
        System.out.println("AdminFacade ---> getAllCustomers");
        try {
            return super.customersDAO.getAllCustomer();
        } catch (Exception ex) {
            throw new CustomerGeneralException(ex.getMessage());
        }
    }

    public Customer getOneCustomers(int customerId) throws CustomerGeneralException {
        System.out.println("AdminFacade ---> getOneCustomers");
        Customer customer = null;
        try {
            customer = super.customersDAO.getOneCustomer(customerId);
        } catch (Exception exception) {
            throw new CustomerGeneralException(exception.getMessage());
        }
        return customer;
    }
}

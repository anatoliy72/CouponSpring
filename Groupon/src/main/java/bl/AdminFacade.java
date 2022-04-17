package bl;

import com.bnhap.groupon.beans.Client.Company;
import com.bnhap.groupon.beans.Client.Customer;
import com.bnhap.groupon.beans.Coupon.Coupon;
import com.bnhap.groupon.beans.Coupon.CustomerCoupon;
import dao.Companies.CompanyGeneralException;
import dao.Companies.CompanyNotFoundException;
import dao.Companies.DuplicateCompanyException;
import dao.Coupon.CouponNotFoundException;
import dao.Customers.CustomerDuplicateException;
import dao.Customers.CustomerGeneralException;
import dao.Customers.CustomerNotFoundExcepton;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminFacade extends ClientFacade {

    public AdminFacade(String email, String password) throws InvalidRegisrationDataException {
        super(email, password);
        if (!(this.email.equals("admin@admin.com") && this.password.equals("admin"))) {
            throw new InvalidRegisrationDataException("Invalid Email Or Password");
        }
    }

    public void addCompany(Company company) throws SQLException, InterruptedException, CompanyGeneralException {
        System.out.println("AdminFacade ---> addCompany");
        if (super.companiesDAO.isCompanyExistsByName(company.getName())) {
            throw new CompanyGeneralException(String.format("Company by name %s exists", company.getName()));
        }
        if (super.companiesDAO.isCompanyExists(company.getName(), company.getPassword())) {
            throw new CompanyGeneralException("This password already exists");
        }
        super.companiesDAO.addCompany(company);
    }

    public void updateCompany(Company company) throws SQLException, InterruptedException {
        System.out.println("AdminFacade ---> updateCompany");
        super.companiesDAO.updateCompany(company);
    }

    public void deleteCompany(int companyId) throws CompanyGeneralException, CouponNotFoundException, SQLException, InterruptedException {
        System.out.println("AdminFacade ---> deleteCompany");
        for (Coupon coupon : super.couponDAO.getAllCouponByCompanyId(companyId)) {
            List<CustomerCoupon> customerCouponList = super.customerCouponDAO.getCustomerCouponsByCoupon(coupon.getId());
            for (CustomerCoupon customerCoupon : customerCouponList) {
                super.customerCouponDAO.deleteCouponCustomerByCoupon(customerCoupon.getCustomerId(), customerCoupon.getCouponId());
            }
            super.couponDAO.deleteCoupon(coupon.getId());
        }
        super.companiesDAO.deleteCompany(companyId);
    }

    public List<Company> getAllCompanies() throws CompanyGeneralException {
        System.out.println("AdminFacade ---> getAllCompanies");
        return super.companiesDAO.getAllCompanies();
    }

    public Company getOneCompany(int companyId) throws CompanyGeneralException, CompanyNotFoundException, SQLException, CouponNotFoundException, InterruptedException {
        System.out.println("AdminFacade ---> getOneCompany");
        return super.companiesDAO.getOneCompany(companyId);
    }

    public void addCustomer(Customer customer) throws CustomerGeneralException, SQLException, CustomerDuplicateException, InterruptedException {
        System.out.println("AdminFacade ---> addCustomer");
        super.customersDAO.checkCustomerEmail(customer.getEmail());
        //super.customersDAO.checkCustomerEmailAndPassword(customer.getEmail(), customer.getPassword());
        super.customersDAO.addCustomer(customer);
    }

    public void updateCustomer(Customer customer) throws SQLException, InterruptedException {
        System.out.println("AdminFacade ---> updateCustomer");
        super.customersDAO.updateCustomer(customer);
    }

    public void deleteCustomer(Customer customer) throws CustomerGeneralException, SQLException, InterruptedException {
        System.out.println("AdminFacade ---> deleteCustomer");
        super.customerCouponDAO.deleteCouponCustomerByCustomer(customer.getId());
        super.customersDAO.deleteCustomer(customer);
    }

    public List<Customer> getAllCustomers() throws SQLException, InterruptedException {
        System.out.println("AdminFacade ---> getAllCustomers");
        return super.customersDAO.getAllCustomer();
    }

    public Customer getOneCustomers(int customerId) throws SQLException, CustomerNotFoundExcepton, InterruptedException {
        System.out.println("AdminFacade ---> getOneCustomers");
        return super.customersDAO.getOneCustomer(customerId);
    }
}

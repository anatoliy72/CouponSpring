package bl;

import dao.Categories.CategoryDAO;
import dao.Categories.CategoryDAOImp;
import dao.Companies.CompaniesDAO;
import dao.Companies.CompaniesDaoImp;
import dao.Coupon.CouponDAO;
import dao.Coupon.CouponDAOImp;
import dao.CustomerCoupon.CustomerCouponDAO;
import dao.CustomerCoupon.CustomerCouponDAOImp;
import dao.Customers.CustomersDAO;
import dao.Customers.CustomersDAOImp;

public abstract class ClientFacade {

    String email, password = null;

    protected CustomersDAO customersDAO = new CustomersDAOImp();
    protected CompaniesDAO companiesDAO = new CompaniesDaoImp();
    protected CouponDAO couponDAO = new CouponDAOImp();
    protected CategoryDAO categoryDAO = new CategoryDAOImp();
    protected CustomerCouponDAO customerCouponDAO = new CustomerCouponDAOImp();


    public ClientFacade(String email, String password) {
        this.email = email;
        this.password = password;
    }

}

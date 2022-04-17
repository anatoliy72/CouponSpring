package bl;

import com.bnhap.groupon.beans.Category.Category;
import com.bnhap.groupon.beans.Client.Company;
import com.bnhap.groupon.beans.Coupon.Coupon;
import com.bnhap.groupon.beans.Coupon.CustomerCoupon;
import dao.Companies.CompanyGeneralException;
import dao.Companies.CompanyNotFoundException;
import dao.Coupon.CouponDuplicateException;
import dao.Coupon.CouponNotFoundException;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class  CompanyFacade extends ClientFacade {

    private int  companyId;

    public int getCompanyId() {
        return companyId;
    }

    public CompanyFacade(String email, String password) throws InvalidRegisrationDataException, SQLException, InterruptedException, CompanyGeneralException, CompanyNotFoundException, CouponNotFoundException {
        super(email, password);
        if (super.companiesDAO.isCompanyExists(this.email, this.password)) {
            this.companyId = super.companiesDAO.getCompanyByEmail(email).getId();
        } else{
            throw new InvalidRegisrationDataException("Invalid Email Or Password");
        }
    }

    public void addCoupon(Coupon coupon) throws SQLException, InterruptedException, CouponDuplicateException {

            if (super.couponDAO.isExistsCoupon(coupon.getCompanyId(), coupon.getTitle())){
                throw new CouponDuplicateException(String.format("Coupon duplicate error - %s ", coupon.toString()));
            }else{
            super.couponDAO.addCoupon(coupon);
        }
    }

    public void updateCoupon(Coupon coupon) throws SQLException, InterruptedException {
        super.couponDAO.updateCoupon(coupon);
    }

    public void deleteCoupon(int couponId) throws SQLException, InterruptedException {
        super.couponDAO.deleteCoupon(couponId);
        for (CustomerCoupon customerCoupon :customerCouponDAO.getCustomerCouponsByCoupon(couponId)) {
            customerCouponDAO.deleteCouponCustomerByCoupon(customerCoupon.getCustomerId(), customerCoupon.getCouponId());        }
    }

    public List<Coupon> getCompanyCoupons() throws SQLException, InterruptedException {
        return super.couponDAO.getAllCoupon();
    }

    public List<Coupon> getCompanyCoupons(Category category) throws SQLException, InterruptedException {
        return couponDAO.getAllCoupon().stream().filter(coupon -> coupon.getCategoryId() == category.getId()).collect(Collectors.toList());
    }

    public List<Coupon> getCompanyCoupons(double maxPrice) throws SQLException, InterruptedException {
        return couponDAO.getAllCoupon().stream().filter(coupon -> coupon.getAmount() <= maxPrice).collect(Collectors.toList());
    }

    public Company getCompanyDetails() throws SQLException, CompanyGeneralException, CompanyNotFoundException, CouponNotFoundException, InterruptedException {
        return companiesDAO.getOneCompany(companyId);
    }


}
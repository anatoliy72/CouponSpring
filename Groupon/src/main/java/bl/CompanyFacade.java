package bl;

import com.bnhap.groupon.beans.Category.Category;
import com.bnhap.groupon.beans.Client.Company;
import com.bnhap.groupon.beans.Coupon.Coupon;
import com.bnhap.groupon.beans.Coupon.CustomerCoupon;
import dao.Companies.CompanyGeneralException;
import dao.Companies.CompanyNotFoundException;
import dao.Coupon.CouponDuplicateException;
import dao.Coupon.CouponGeneralException;
import dao.Coupon.CouponNotFoundException;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CompanyFacade extends ClientFacade {

    private int companyId;

    public int getCompanyId() {
        return companyId;
    }

    public CompanyFacade(String email, String password) throws InvalidRegisrationDataException, CompanyGeneralException {
        super(email, password);
        try {
            if (super.companiesDAO.isCompanyExists(this.email, this.password)) {
                this.companyId = super.companiesDAO.getCompanyByEmail(email).getId();
            } else {
                throw new InvalidRegisrationDataException("Invalid Email Or Password");
            }
        } catch (InvalidRegisrationDataException invalidRegisrationDataException) {
            throw invalidRegisrationDataException;
        } catch (Exception exception) {
            throw new CompanyGeneralException(exception.getMessage());
        }
    }

    public void addCoupon(Coupon coupon) throws CouponGeneralException, CouponDuplicateException {
        System.out.println("CompanyFacade ---> addCoupon --> start coupon: " + coupon.toString());
        try {
            if (super.couponDAO.isExistsCoupon(coupon.getCompanyId(), coupon.getTitle())) {
                throw new CouponDuplicateException(String.format("Coupon duplicate error - %s ", coupon.toString()));
            }
            super.couponDAO.addCoupon(coupon);
        } catch (Exception ex) {
            throw new CouponGeneralException(ex.getMessage());
        }
    }

    public void updateCoupon(Coupon coupon) throws CompanyGeneralException {
        System.out.println("CompanyFacade ---> updateCoupon --> start coupon: " + coupon.toString());
        try {
            super.couponDAO.updateCoupon(coupon);
        } catch (Exception e) {
            throw new CompanyGeneralException(e.getMessage());
        }
    }

    public void deleteCoupon(int couponId) throws CouponGeneralException {
        System.out.println("CompanyFacade ---> deleteCoupon --> start couponId: " + couponId);
        try {
            super.couponDAO.deleteCoupon(couponId);
            for (CustomerCoupon customerCoupon : customerCouponDAO.getCustomerCouponsByCoupon(couponId)) {
                customerCouponDAO.deleteCouponCustomerByCoupon(customerCoupon.getCustomerId(), customerCoupon.getCouponId());
            }
        } catch (Exception exception) {
            throw new CouponGeneralException(exception.getMessage());
        }
    }

    public List<Coupon> getCompanyCoupons() throws CompanyGeneralException {
        System.out.println("CompanyFacade ---> getCompanyCoupons --> start");
        List<Coupon> couponList = null;
        try {
            couponList = super.couponDAO.getAllCoupon();
        } catch (Exception ex) {
            throw new CompanyGeneralException(ex.getMessage());
        }
        return couponList;
    }

    public List<Coupon> getCompanyCoupons(Category category) throws CompanyGeneralException {
        System.out.println("CompanyFacade ---> getCompanyCoupons --> start category: " + category.toString());
        List<Coupon> couponList = null;
        try {
            couponList = couponDAO.getAllCoupon()
                    .stream().filter(coupon -> coupon.getCategoryId() == category.getId())
                    .collect(Collectors.toList());
        } catch (Exception ex) {
            throw new CompanyGeneralException(ex.getMessage());
        }
        return couponList;
    }

    public List<Coupon> getCompanyCoupons(double maxPrice) throws CompanyGeneralException {
        System.out.println("CompanyFacade ---> getCompanyCoupons --> start maxPrice: " + maxPrice);
        List<Coupon> couponList = null;
        try {
            couponList = couponDAO.getAllCoupon()
                    .stream()
                    .filter(coupon -> coupon.getAmount() <= maxPrice)
                    .collect(Collectors.toList());
        } catch (Exception ex) {
            throw new CompanyGeneralException(ex.getMessage());
        }
        return couponList;
    }

    public Company getCompanyDetails() throws CompanyNotFoundException, CompanyGeneralException {
        System.out.println("CompanyFacade ---> getCompanyCoupons --> start ");
        Company company = null;
        try {
            company = companiesDAO.getOneCompany(companyId);
        } catch (CompanyNotFoundException companyNotFoundException) {
            throw companyNotFoundException;
        } catch (Exception ex) {
            throw new CompanyGeneralException(ex.getMessage());
        }
        return company;
    }


}
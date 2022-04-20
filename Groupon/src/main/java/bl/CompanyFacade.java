package bl;

import com.bnhap.groupon.beans.Client.Company;
import com.bnhap.groupon.beans.Coupon.Coupon;
import com.bnhap.groupon.beans.Coupon.CustomerCoupon;
import com.bnhap.groupon.beans.Enums.CategoryEnum;
import dao.Categories.CategoryGeneralException;
import dao.Companies.CompanyGeneralException;
import dao.Coupon.CouponDuplicateException;
import dao.Coupon.CouponGeneralException;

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
            if (super.companiesDAO.isCompanyExists(email, password)) {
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
        } catch (CouponDuplicateException couponDuplicateException) {
            throw couponDuplicateException;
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
            for (CustomerCoupon customerCoupon : customerCouponDAO.getCustomerCouponsByCoupon(couponId)) {
                customerCouponDAO.deleteCouponCustomerByCoupon(customerCoupon.getCustomerId(), customerCoupon.getCouponId());
                System.out.println(String.format("History buying a couponId %d by customerId %d has been deleted."
                        , customerCoupon.getCouponId(), customerCoupon.getCustomerId()));
            }
            super.couponDAO.deleteCoupon(couponId);
        } catch (Exception exception) {
            throw new CouponGeneralException(exception.getMessage());
        }
    }

    public List<Coupon> getCompanyCoupons() throws CompanyGeneralException {
        System.out.println("CompanyFacade ---> getCompanyCoupons --> start");
        List<Coupon> couponList = null;
        try {
            couponList = super.couponDAO.getAllCoupon().stream()
                    .filter(coupon -> coupon.getCompanyId() == companyId).collect(Collectors.toList());
        } catch (Exception ex) {
            throw new CompanyGeneralException(ex.getMessage());
        }
        //couponList.forEach(System.out::println);
        return couponList;
    }

    public List<Coupon> getCompanyCoupons(CategoryEnum category) throws CompanyGeneralException, CategoryGeneralException {
        System.out.println("CompanyFacade ---> getCompanyCoupons --> start category: " + category.toString());
        List<Coupon> couponList = null;
        int categoryId = categoryDAO.getCategoryId(category.name());
        try {
            couponList = couponDAO.getAllCoupon()
                    .stream().filter(coupon -> (coupon.getCompanyId() == this.companyId
                            && coupon.getCategoryId() == categoryId))
                    .collect(Collectors.toList());
        } catch (Exception ex) {
            throw new CompanyGeneralException(ex.getMessage());
        }
        //System.out.println("Coupon list: ");
        //couponList.forEach(System.out::println);
        return couponList;
    }

    public List<Coupon> getCompanyCoupons(double maxPrice) throws CompanyGeneralException {
        System.out.println("CompanyFacade ---> getCompanyCoupons --> start maxPrice: " + maxPrice);
        List<Coupon> couponList = null;
        try {
            couponList = couponDAO.getAllCoupon()
                    .stream()
                    .filter(coupon -> coupon.getCompanyId() == this.companyId && coupon.getPrice() <= maxPrice)
                    .collect(Collectors.toList());
        } catch (Exception ex) {
            throw new CompanyGeneralException(ex.getMessage());
        }
        //System.out.println("Coupon list: ");
        //couponList.forEach(System.out::println);
        return couponList;
    }

    public Company getCompanyDetails() throws CompanyGeneralException {
        System.out.println("CompanyFacade ---> getCompanyCoupons --> start ");
        try {
            return companiesDAO.getOneCompany(this.companyId);

        } catch (Exception ex) {
            throw new CompanyGeneralException(ex.getMessage());
        }
    }


}
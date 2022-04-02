package dao.Coupon;

import com.bnhap.groupon.beans.Coupon.Coupon;

import java.util.ArrayList;
import java.util.List;

public class CouponDAOImp implements CouponDAO{
    @Override
    public void addCoupon(Coupon coupon) {

    }

    @Override
    public void updateCoupon(Coupon coupon) {

    }

    @Override
    public void deleteCoupon(int couponId) {

    }

    @Override
    public List<Coupon> getAllCoupon() {
        return null;
    }

    @Override
    public List<Coupon> getAllCoupon(int companyId) {
        List<Coupon> couponList = new ArrayList<>();
        //todo return from db
        return couponList;
    }

    @Override
    public Coupon getOneCoupon(int couponId) {
        return null;
    }

    @Override
    public void addCouponPurchase(int customerId, int couponId) {

    }

    @Override
    public void deleteCouponPurchase(int customerId, int couponId) {

    }
}

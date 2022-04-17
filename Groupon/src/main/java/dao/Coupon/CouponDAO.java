package dao.Coupon;

import com.bnhap.groupon.beans.Coupon.Coupon;

import java.sql.SQLException;
import java.util.List;

public interface CouponDAO {

    void addCoupon(Coupon coupon) throws SQLException, InterruptedException;
    void updateCoupon(Coupon coupon) throws SQLException, InterruptedException;
    void deleteCoupon(int couponId) throws SQLException, InterruptedException;
    List<Coupon> getAllCoupon() throws SQLException, InterruptedException;
    List<Coupon> getAllCouponByCompanyId(int companyId) throws CouponNotFoundException;
    List<Coupon> getAllCouponByCustomerId(int customerId) throws SQLException, InterruptedException, CouponNotFoundException;
    Coupon getOneCoupon(int couponId) throws SQLException, InterruptedException, CouponNotFoundException;
    void addCouponPurchase(int customerId, int couponId) throws SQLException, InterruptedException;
    void deleteCouponPurchase(int customerId, int couponId) throws SQLException, InterruptedException;
    int getLastCouponId() throws SQLException, InterruptedException, CouponNotFoundException;
    boolean isExistsCoupon(int companyId, String title) throws SQLException, InterruptedException;
}

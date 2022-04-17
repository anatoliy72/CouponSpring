package dao.CustomerCoupon;

import com.bnhap.groupon.beans.Client.Customer;
import com.bnhap.groupon.beans.Coupon.Coupon;
import com.bnhap.groupon.beans.Coupon.CustomerCoupon;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CustomerCouponDAO {

    void addCustomerCoupon(int customerId, int couponId) throws SQLException, InterruptedException;
    void deleteCouponCustomerByCoupon(int customerId, int couponId) throws SQLException, InterruptedException;
    void deleteCouponCustomerByCustomer(int customerId) throws SQLException, InterruptedException;
    List<CustomerCoupon> getCustomerCouponsByCustomers(int customerId) throws SQLException, InterruptedException;
    List<CustomerCoupon> getCustomerCouponsByCoupon(int couponId) throws SQLException, InterruptedException;
}

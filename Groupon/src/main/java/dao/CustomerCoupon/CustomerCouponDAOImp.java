package dao.CustomerCoupon;

import com.bnhap.groupon.beans.Coupon.CustomerCoupon;
import db.JDBCUtils;
import db.ResultsUtils;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CustomerCouponDAOImp implements CustomerCouponDAO {

    private final String QUERY_SELECT_BY_COUPON = "SELECT customer_id, coupon_id FROM groupon.customers_vs_coupons WHERE coupon_id = ?;";
    private final String QUERY_SELECT_BY_CUSTOMER = "SELECT customer_id, coupon_id FROM groupon.customers_vs_coupons WHERE customer_id = ?;";
    private final String QUERY_INSERT_CUSTOMER_COUPON = "INSERT INTO groupon.customers_vs_coupons (customer_id,coupon_id) VALUES (?,?);";
    private final String QUERY_DELETE_CUSTOMER_COUPON_BY_COUPON = "DELETE FROM groupon.customers_vs_coupons WHERE customer_id = ? AND coupon_id = ?;";
    private final String QUERY_DELETE_CUSTOMER_COUPON_BY_CUSTOMER = "DELETE FROM groupon.customers_vs_coupons WHERE customer_id = ?;";
    private final String QUERY_IS_COUPON_EXISTS = "SELECT EXISTS(SELECT coupon_id FROM groupon.customers_vs_coupons WHERE customer_id = ? and coupon_id = ?) as res;";

    @Override
    public boolean isCouponExists(int customerId, int couponId) throws SQLException, InterruptedException {
        boolean result = false;
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, customerId);
        map.put(2, couponId);
        List<?> res = JDBCUtils.executeResults(QUERY_IS_COUPON_EXISTS, map);
        for (Object row : res) {
            if (ResultsUtils.fromHashMapToBoolean((HashMap<Integer, Object>) row)) {
                result = true;
                break;
            }
        }
        return result;
    }

    @Override
    public void addCustomerCoupon(int customerId, int couponId) throws SQLException, InterruptedException {
        //System.out.println(String.format("CustomerCouponDAOImp --> addCustomerCoupon by customerId %d and couponId %d.", customerId, couponId));
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, customerId);
        map.put(2, couponId);
        JDBCUtils.execute(QUERY_INSERT_CUSTOMER_COUPON, map);
    }

    @Override
    public void deleteCouponCustomerByCoupon(int customerId, int couponId) throws SQLException, InterruptedException {
        //System.out.println(String.format("CustomerCouponDAOImp --> deleteCouponCustomerByCoupon by customerId %d and couponId %d.", customerId, couponId));
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, customerId);
        map.put(2, couponId);
        JDBCUtils.execute(QUERY_DELETE_CUSTOMER_COUPON_BY_COUPON, map);
    }

    @Override
    public void deleteCouponCustomerByCustomer(int customerId) throws SQLException, InterruptedException {
        // System.out.println("CustomerCouponDAOImp --> deleteCouponCustomerByCustomer ------------> customerId: " + customerId);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, customerId);
        JDBCUtils.execute(QUERY_DELETE_CUSTOMER_COUPON_BY_CUSTOMER, map);
    }

    @Override
    public List<CustomerCoupon> getCustomerCouponsByCustomers(int customerId) throws SQLException, InterruptedException {
        //System.out.println("CustomerCouponDAOImp --> getCustomerCouponsByCustomers ------------> customerId: " + customerId);
        List<CustomerCoupon> customerCouponList = new ArrayList<>();
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, customerId);
        List<?> res = JDBCUtils.executeResults(QUERY_SELECT_BY_CUSTOMER, map);
        for (Object row : res) {
            customerCouponList.add(ResultsUtils.fromHashMapToCustomerCoupon((HashMap<Integer, Object>) row));
        }
        return customerCouponList;
    }

    @Override
    public List<CustomerCoupon> getCustomerCouponsByCoupon(int couponId) throws SQLException, InterruptedException {
        //System.out.println("CustomerCouponDAOImp --> getCustomerCouponsByCoupon ------------> couponId: " + couponId);
        List<CustomerCoupon> customerCouponList = new ArrayList<>();
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, couponId);
        List<?> res = JDBCUtils.executeResults(QUERY_SELECT_BY_COUPON, map);
        for (Object row : res) {
            customerCouponList.add(ResultsUtils.fromHashMapToCustomerCoupon((HashMap<Integer, Object>) row));
        }
        return customerCouponList;
    }
}

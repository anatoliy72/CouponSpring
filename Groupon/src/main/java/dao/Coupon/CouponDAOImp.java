package dao.Coupon;

import com.bnhap.groupon.beans.Coupon.Coupon;
import com.bnhap.groupon.beans.Coupon.CustomerCoupon;
import dao.CustomerCoupon.CustomerCouponDAOImp;
import db.JDBCUtils;
import db.ResultsUtils;

import java.sql.SQLException;
import java.util.*;

public class CouponDAOImp implements CouponDAO{

    private final String QUERY_SELECT_ALL_COUPONS =
                                                "SELECT id, company_id, category_id, title,description,start_date, end_date, amount, price, image " +
                                                "FROM groupon.coupons;";

    private final String QUERY_SELECT_COUPON_BY_ID = "SELECT id, company_id, category_id, title,description,start_date, end_date, amount, price, image " +
                                                "FROM groupon.coupons " +
                                                "WHERE `id` = ?;";

    private final String QUERY_EXISTS_COUPON_BY_COMPANY_ID_AND_TITLE =
                                                "SELECT EXISTS (SELECT id " +
                                                "FROM groupon.coupons " +
                                                "WHERE company_id = ? and title = ? and id > 0) AS res;";

    private final String QUERY_SELECT_COUPONS_BY_COMPANY =
                                             "SELECT id, company_id, category_id, title,description,start_date, end_date, amount, price, image " +
                                                "FROM groupon.coupons " +
                                                "WHERE company_id = ?;";

    private final String QUERY_INSERT_COUPON =
                                            "INSERT INTO `groupon`.`coupons` (company_id, category_id, title, " +
                                            "description, start_date, end_date, amount, price, image) VALUES (?,?,?,?,?,?,?,?,?);";


    private final String QUERY_UPDATE_COUPON =
                                            "UPDATE groupon.coupons " +
                                            "SET company_id = ?, category_id = ?, title = ?,description = ?,start_date = ?," +
                                            "end_date = ?,amount = ?, price = ?,image = ?" +
                                            "WHERE id = ?;";

    private final String QUERY_DELETE_COUPON =
                                            "DELETE FROM groupon.coupons WHERE id = ?;";

    private final String QUERY_GET_LAST_COUPON =
                                            "SELECT id, company_id, category_id, title,description,start_date, end_date, amount, price, image" +
                                             " FROM groupon.coupons WHERE id = LAST_INSERT_ID()";

    @Override
    public void addCoupon(Coupon coupon) throws SQLException, InterruptedException {
        System.out.println("CouponDAOImp --> addCoupon --> params: " + coupon);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, coupon.getCompanyId());
        map.put(2, coupon.getCategoryId());
        map.put(3, coupon.getTitle());
        map.put(4, coupon.getDescription());
        map.put(5, coupon.getStartDate().toString());
        map.put(6, coupon.getEndDate().toString());
        map.put(7, coupon.getAmount());
        map.put(8, coupon.getPrice());
        map.put(9, coupon.getImage());
        JDBCUtils.execute(QUERY_INSERT_COUPON, map);
    }

    @Override
    public void updateCoupon(Coupon coupon) throws SQLException, InterruptedException {
        System.out.println("CouponDAOImp --> updateCoupon --> params: " + coupon);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, coupon.getCompanyId());
        map.put(2, coupon.getCategoryId());
        map.put(3, coupon.getTitle());
        map.put(4, coupon.getDescription());
        map.put(5, coupon.getStartDate().toString());
        map.put(6, coupon.getEndDate().toString());
        map.put(7, coupon.getAmount());
        map.put(8, coupon.getPrice());
        map.put(9, coupon.getImage());
        map.put(10, coupon.getId());
        JDBCUtils.execute(QUERY_UPDATE_COUPON, map);
    }

    @Override
    public void deleteCoupon(int couponId) throws SQLException, InterruptedException {
        System.out.println("CouponDAOImp --> deleteCoupon --> couponId: " + couponId);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, couponId);
        JDBCUtils.execute(QUERY_DELETE_COUPON, map);
    }

    @Override
    public List<Coupon> getAllCoupon() throws SQLException, InterruptedException {
        System.out.println("CouponDAOImp --> getAllCoupon --> ");
        return getCoupons(QUERY_SELECT_ALL_COUPONS);
    }

    @Override
    public List<Coupon> getAllCouponByCompanyId(int companyId) throws CouponNotFoundException {
        System.out.println("CouponDAOImp --> getAllCouponByCompanyId --> companyId: " + companyId);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, companyId);
        try{
            return getCoupon(QUERY_SELECT_COUPONS_BY_COMPANY, map);
        }catch (Exception e){
            throw new CouponNotFoundException(String.format("Not found any coupons for companyId %d", companyId));
        }

    }

    @Override
    public List<Coupon> getAllCouponByCustomerId(int customerId) throws SQLException, InterruptedException, CouponNotFoundException {
        System.out.println("CouponDAOImp --> getAllCouponByCustomerId --> customerId: " + customerId);
        List<Coupon> couponList = new ArrayList<>();
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, customerId);
        CustomerCouponDAOImp customerCouponDAOImp = new CustomerCouponDAOImp();
        for (CustomerCoupon customerCoupon: customerCouponDAOImp.getCustomerCouponsByCustomers(customerId)) {
            couponList.add(getOneCoupon(customerCoupon.getCouponId()));
        }
        return  couponList;
    }

    @Override
    public Coupon getOneCoupon(int couponId) throws SQLException, InterruptedException, CouponNotFoundException {
        System.out.println("CouponDAOImp --> getOneCoupon --> params: " + "couponId " + couponId);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, couponId);
        // todo to test
        return getCoupon(QUERY_SELECT_COUPONS_BY_COMPANY, map).stream()
                .findFirst().orElseThrow(() -> new CouponNotFoundException(String.format("CouponId %d not found", couponId)));
    }

    @Override
    public void addCouponPurchase(int customerId, int couponId) throws SQLException, InterruptedException {
        System.out.println("CouponDAOImp --> addCouponPurchase --> params: " + "customerId " + customerId + "couponId " + couponId );
        CustomerCouponDAOImp customerCouponDAOImp = new CustomerCouponDAOImp();
        customerCouponDAOImp.addCustomerCoupon(customerId, couponId);
    }

    @Override
    public void deleteCouponPurchase(int customerId, int couponId) throws SQLException, InterruptedException {
        System.out.println("CouponDAOImp --> deleteCouponPurchase --> params: " + "customerId " + customerId + "couponId " + couponId);
        CustomerCouponDAOImp customerCouponDAOImp = new CustomerCouponDAOImp();
        customerCouponDAOImp.deleteCouponCustomerByCoupon(customerId, couponId);
    }

    @Override
    public int getLastCouponId() throws SQLException, InterruptedException, CouponNotFoundException {
        return  getCoupons(QUERY_GET_LAST_COUPON).stream().findFirst().orElseThrow(() -> new CouponNotFoundException("Coupon not found")).getId();
    }

    @Override
    public boolean isExistsCoupon(int companyId, String title) throws SQLException, InterruptedException {
        System.out.println("isExistsCoupon ------------> params: " + companyId + " " + title);
        boolean result = false;
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, companyId);
        map.put(2, title);
        List<?> res  = JDBCUtils.executeResults(QUERY_EXISTS_COUPON_BY_COMPANY_ID_AND_TITLE, map);
        for (Object row : res){
            if (ResultsUtils.fromHashMapToBoolean((HashMap<Integer, Object>) row)){
                result = true;
                break;
            }
        }
        System.out.println("isExistsCoupon ------------>" + result);
        return result;
    }

    private List<Coupon> getCoupon (String queryString, Map<Integer, Object> map) throws SQLException, InterruptedException {
        List<Coupon> couponList = new ArrayList<>();
        Coupon coupon;
        List<?> res;
        res = JDBCUtils.executeResults(queryString, map);
        for (Object row : res) {
            coupon = ResultsUtils.fromHashMapToCoupon((HashMap<Integer, Object>) row);
            couponList.add(coupon);
        }
        return couponList;
    }
    private List<Coupon> getCoupons (String queryString) throws SQLException, InterruptedException {
        List<Coupon> couponList = new ArrayList<>();
        Coupon coupon;
        List<?> res;
        res = JDBCUtils.executeResults(queryString);
        for (Object row : res) {
            coupon = ResultsUtils.fromHashMapToCoupon((HashMap<Integer, Object>) row);
            couponList.add(coupon);
        }
        return couponList;
    }
}

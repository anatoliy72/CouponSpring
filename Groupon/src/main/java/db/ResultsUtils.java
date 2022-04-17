package db;


import com.bnhap.groupon.beans.Client.Client;
import com.bnhap.groupon.beans.Client.Company;
import com.bnhap.groupon.beans.Client.Customer;
import com.bnhap.groupon.beans.Category.Category;
import com.bnhap.groupon.beans.Coupon.Coupon;
import com.bnhap.groupon.beans.Coupon.CustomerCoupon;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ResultsUtils {

    public static Client fromHashMapToCompany(HashMap<Integer, Object> map) {
        List<Coupon> couponList = new ArrayList();
        int id = (int) map.get("id");
        String name = (String) map.get("name");
        String email = (String) (map.get("email"));
        String password = (String) map.get("password");
        return new Company(id, name, email, password, couponList);
    }

    public static Client fromHashMapToCustomer(HashMap<Integer, Object> map) {
        List<Coupon> couponList = new ArrayList();
        int id = (int) map.get("id");
        String firstName = (String) map.get("firstName");
        String lastName = (String) (map.get("lastName"));
        String email = (String) map.get("email");
        String password = (String) map.get("password");
        return new Customer(id, firstName, lastName, email, password, couponList);
    }

    public static CustomerCoupon fromHashMapToCustomerCoupon(HashMap<Integer, Object> map) {
        int customerId = (int) map.get("customer_id");
        int couponId = (int) (map.get("coupon_id"));
        return new CustomerCoupon(customerId,couponId );
    }


    public static boolean fromHashMapToBoolean(HashMap<Integer, Object> map) {
        long res = (long) map.get("res");
        return (res == 1);
    }

    public static double fromHashMapToDouble(HashMap<Integer, Object> map) {
        return (double) map.get("res");
    }

    public static Long fromHashMapToLong(HashMap<Integer, Object> map) {
        return (Long) map.get("res");
    }

    public static Category fromHashMapToCategory(HashMap<Integer, Object> map) {

        int id = (int) map.get("id");
        String categoryName = (String) map.get("name");
        return new Category(id, categoryName);

    }

    public static Coupon fromHashMapToCoupon(HashMap<Integer, Object> map) {
        DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE;
        int id = (int) map.get("id");
        int companyId = (int) map.get("company_id");
        int categoryId = (int) map.get("category_id");
        String title = (String) map.get("title");
        String description = (String) map.get("description");
        LocalDate startDate =  LocalDate.parse(map.get("start_date").toString(), formatter);
        LocalDate endDate = LocalDate.parse(map.get("end_date").toString(), formatter);
        int amount = (int) map.get("amount");
        double price = (double) map.get("price");
        String image = (String) map.get("image");
        return new Coupon(id, companyId, categoryId, title, description, startDate, endDate, amount, price,image);
    }
}

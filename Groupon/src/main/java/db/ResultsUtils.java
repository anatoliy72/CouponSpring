package db;


import com.bnhap.groupon.beans.Client.Client;
import com.bnhap.groupon.beans.Client.Company;
import com.bnhap.groupon.beans.Client.CompanyImp;
import com.bnhap.groupon.beans.Coupon.Coupon;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ResultsUtils {

    public static Client fromHashMapToCompany(HashMap<Integer, Object> map) {
        List<Coupon> couponList = new ArrayList();
        int id = (int) map.get("id");
        String name = (String) map.get("name");
        String  email = (String)(map.get("email"));
        String password = (String) map.get("password");
        return new CompanyImp(id, name, email, password, couponList);
    }
    public static Client fromHashMapToCustomer(HashMap<Integer, Object> map) {
            return null;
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

}

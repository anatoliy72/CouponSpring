package db;

import beans.Cat;

import java.util.HashMap;

/**
 * Created by kobis on 21 Mar, 2022
 */
public class ResultsUtils {

    public static Cat fromHashMapToCat(HashMap<Integer, Object> map) {

        int id = (int) map.get("id");
        String name = (String) map.get("name");
        float weight = (float) ((double) (map.get("weight")));
        String city = (String) map.get("city");
        Cat cat = new Cat(id, name, weight, city);
        return cat;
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

package dao;

import beans.Cat;
import com.google.protobuf.MapEntry;
import db.JDBCUtils;
import db.ResultsUtils;

import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;

/**
 * Created by kobis on 21 Mar, 2022
 */
public class CatDAOImpl implements CatDAO {

    private static final String QUERY_INSERT = "INSERT INTO `animals`.`cats` (`name`, `weight`, `city`) VALUES (?, ?, ?);\n";
    private static final String QUERY_UPDATE = "UPDATE `animals`.`cats` SET `name` = ?, `weight` = ?, `city` = ? WHERE (`id` = ?);\n";
    private static final String QUERY_DELETE = "DELETE FROM `animals`.`cats` WHERE (`id` = ?);";
    private static final String QUERY_ALL_CATS = "SELECT * FROM animals.cats;";
    private static final String QUERY_ONE_CAT = "SELECT * FROM animals.cats where id=?";
    private static final String QUERY_IS_EXIST = "select exists(SELECT * FROM animals.cats where id=?) as res";
    private static final String QUERY_SELECT_ALL_CATS_BY_NAME = "SELECT * FROM animals.cats where name=?;";
    private static final String QUERY_SELECT_ALL_CATS_BY_WEIGHT_OVER = "SELECT * FROM animals.cats where weight > ?;";
    private static final String QUERY_SELECT_ALL_CATS_BY_CITY_AND_WEIGHT_UNDER = "SELECT * FROM animals.cats where city = ? and weight < ?;";
    private static final String QUERY_CAT_AVG_WEIGHT = "SELECT AVG(weight) as res  FROM animals.cats;";
    private static final String QUERY_CAT_COUNT = "SELECT COUNT(*) as res  FROM animals.cats;";

    @Override
    public void addCat(Cat cat) throws SQLException, InterruptedException {

        Map<Integer, Object> map = new HashMap<>();
        map.put(1, cat.getName());
        map.put(2, cat.getWeight());
        map.put(3, cat.getCity());

        JDBCUtils.execute(QUERY_INSERT, map);

    }

    @Override
    public void updateCat(int catId, Cat cat) throws SQLException, InterruptedException {

        Map<Integer, Object> map = new HashMap<>();
        map.put(1, cat.getName());
        map.put(2, cat.getWeight());
        map.put(3, cat.getCity());
        map.put(4, catId);

        JDBCUtils.execute(QUERY_UPDATE, map);
    }

    @Override
    public void deleteCat(int catID) throws SQLException, InterruptedException {
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, catID);
        JDBCUtils.execute(QUERY_DELETE, map);
    }

    @Override
    public List<Cat> findAll() throws SQLException, InterruptedException {
        List<Cat> cats = new ArrayList<>();

        List<?> res = JDBCUtils.executeResults(QUERY_ALL_CATS);
        for (Object row : res) {
            cats.add(ResultsUtils.fromHashMapToCat((HashMap<Integer, Object>) row));
        }
        return cats;
    }

    @Override
    public Cat findById(int catId) throws SQLException, InterruptedException {
        Cat cat = null;

        Map<Integer, Object> map = new HashMap<>();
        map.put(1, catId);
        List<?> res = JDBCUtils.executeResults(QUERY_ONE_CAT, map);
        for (Object row : res) {
            cat = (ResultsUtils.fromHashMapToCat((HashMap<Integer, Object>) row));
            break;
        }
        return cat;
    }

    @Override
    public boolean isCatExist(int catId) throws SQLException, InterruptedException {
        boolean isExist = false;

        Map<Integer, Object> map = new HashMap<>();
        map.put(1, catId);

        List<?> res = JDBCUtils.executeResults(QUERY_IS_EXIST, map);
        for (Object row : res) {
            isExist = ResultsUtils.fromHashMapToBoolean((HashMap<Integer, Object>) row);
            break;
        }

        return isExist;
    }

    @Override
    public List<Cat> getAllCatsByName(String name) throws SQLException, InterruptedException {
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, name);
        return getCats(QUERY_SELECT_ALL_CATS_BY_NAME, map);
    }

    @Override
    public List<Cat> getAllCatsByWeightOver(float weight) throws SQLException, InterruptedException {

        Map<Integer, Object> map = new HashMap<>();
        map.put(1, weight);
        return getCats(QUERY_SELECT_ALL_CATS_BY_WEIGHT_OVER, map);
    }

    @Override
    public List<Cat> getAllCatsByCityAndByWeightUnder(String city, float weight) throws SQLException, InterruptedException {

        Map<Integer, Object> map = new HashMap<>();
        map.put(1, city);
        map.put(2, weight);
        return getCats(QUERY_SELECT_ALL_CATS_BY_CITY_AND_WEIGHT_UNDER, map);
    }


    @Override
    public double catsAvgWeight() {

        double catAvg = 0;
        try {

            for (Object row : JDBCUtils.executeResults(QUERY_CAT_AVG_WEIGHT)) {
                catAvg = (ResultsUtils.fromHashMapToDouble((HashMap<Integer, Object>) row));
            }
        } catch (SQLException | InterruptedException ex) {
            System.out.println(ex.getMessage());
        }
        return catAvg;
    }

    @Override
    public int count() {
        long catCount = 0;
        try {
            for (Object row : JDBCUtils.executeResults(QUERY_CAT_COUNT)) {
                catCount =  ResultsUtils.fromHashMapToLong((HashMap<Integer, Object>) row);
            }
        } catch (SQLException | InterruptedException ex) {
            System.out.println(ex.getMessage());
        }
        return (int)catCount;
    }

    private List<Cat> getCats(String querryString, Map<Integer, Object> map) throws SQLException, InterruptedException {
        List<Cat> catsList = new ArrayList<>();
        Cat cat = null;
        List<?> res = JDBCUtils.executeResults(querryString, map);
        for (Object row : res) {
            cat = (ResultsUtils.fromHashMapToCat((HashMap<Integer, Object>) row));
            catsList.add(cat);
        }
        return catsList;
    }

}

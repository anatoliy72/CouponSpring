package dao;

import beans.Cat;

import java.sql.SQLException;
import java.util.List;

/**
 * Created by kobis on 21 Mar, 2022
 */
// DAO = Data Access Object
public interface CatDAO {

    void addCat(Cat cat) throws SQLException;
    void updateCat(int catId, Cat cat) throws SQLException;
    void deleteCat(int catID) throws SQLException;

    List<Cat> findAll() throws SQLException;
    Cat findById(int catId) throws SQLException;

    boolean isCatExist(int catId) throws SQLException;

    List<Cat> getAllCatsByName(String name) throws SQLException;
    List<Cat> getAllCatsByWeightOver(float weight) throws SQLException;
    List<Cat> getAllCatsByCityAndByWeightUnder(String city,float weight) throws SQLException;
    double catsAvgWeight();
    int count();
}

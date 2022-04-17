package dao.Categories;

import com.bnhap.groupon.beans.Category.Category;
import db.JDBCUtils;
import db.ResultsUtils;

import java.sql.SQLException;
import java.util.*;

public class CategoryDAOImp implements  CategoryDAO{

    private final String QUERY_INSERT_CATEGORY = "INSERT INTO groupon.categories (name) VALUES(?);";
    private final String QUERY_GET_CATEGORY_ID_BY_NAME = "SELECT id, name FROM groupon.categories WHERE name = ?;";

    @Override
    public int getCategory(String name) throws SQLException, InterruptedException {
        System.out.printf("%s.getCategory by %s ------------> start\n", this.getClass().getSimpleName(), name);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, name);
        return getCategories(QUERY_GET_CATEGORY_ID_BY_NAME, map).get(0).getId();
    }

    @Override
    public void addCategory(String categoryName) throws SQLException, InterruptedException {
        System.out.printf("%s.addCategory %s ------------> start\n", this.getClass().getSimpleName(), categoryName);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, categoryName);
        JDBCUtils.execute(QUERY_INSERT_CATEGORY, map);
    }

    private List<Category> getCategories(String queryString, Map<Integer, Object> map) throws SQLException, InterruptedException {
        System.out.printf("%s.getCategories ------------> start\n", this.getClass().getSimpleName());
        List<Category> categories = new ArrayList<>();
        Category category;
        List<?> res;
        res = JDBCUtils.executeResults(queryString, map);
        for (Object row : res) {
            category = ResultsUtils.fromHashMapToCategory((HashMap<Integer, Object>) row);
            categories.add(category);
        }
        System.out.printf("categories %s\n", categories);
        return categories;
    }
}

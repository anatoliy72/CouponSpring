package dao.Categories;

import com.bnhap.groupon.beans.Category.Category;
import db.JDBCUtils;
import db.ResultsUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CategoryDAOImp implements CategoryDAO {

    private final String QUERY_INSERT_CATEGORY = "INSERT INTO groupon.categories (name) VALUES(?);";
    private final String QUERY_GET_CATEGORY_ID_BY_NAME = "SELECT id, name FROM groupon.categories WHERE name = ?;";

    @Override
    public int getCategoryId(String name) throws CategoryGeneralException {
        //System.out.printf("%s.getCategory by %s ------------> start\n", this.getClass().getSimpleName(), name);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, name);
        return getCategories(QUERY_GET_CATEGORY_ID_BY_NAME, map).get(0).getId();
    }

    @Override
    public void addCategory(String categoryName) throws CategoryGeneralException {
        //System.out.printf("%s.addCategory %s ------------> start\n", this.getClass().getSimpleName(), categoryName);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, categoryName);
        try {
            JDBCUtils.execute(QUERY_INSERT_CATEGORY, map);
        } catch (Exception ex) {
            throw new CategoryGeneralException(ex.getMessage());
        }
        System.out.println(String.format("Category %s inserted", categoryName));
    }

    private List<Category> getCategories(String queryString, Map<Integer, Object> map) throws CategoryGeneralException {
        //System.out.printf("%s.getCategories ------------> start\n", this.getClass().getSimpleName());
        List<Category> categoryList = new ArrayList<>();
        Category category;
        List<?> res;
        try {
            res = JDBCUtils.executeResults(queryString, map);
            for (Object row : res) {
                category = ResultsUtils.fromHashMapToCategory((HashMap<Integer, Object>) row);
                categoryList.add(category);
            }
        } catch (Exception e) {
            throw new CategoryGeneralException(e.getMessage());
        }
        return categoryList;
    }
}

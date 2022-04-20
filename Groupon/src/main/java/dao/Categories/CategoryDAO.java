package dao.Categories;

public interface CategoryDAO {

    int getCategoryId(String name) throws CategoryGeneralException;

    void addCategory(String categoryName) throws CategoryGeneralException;
}

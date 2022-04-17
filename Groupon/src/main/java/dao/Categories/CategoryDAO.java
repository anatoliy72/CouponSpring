package dao.Categories;

import com.bnhap.groupon.beans.Enums.CategoryEnum;

import java.sql.SQLException;
import java.util.Optional;

public interface CategoryDAO {

        int getCategory(String name) throws SQLException, InterruptedException;
        void addCategory(String categoryName) throws SQLException, InterruptedException;
}

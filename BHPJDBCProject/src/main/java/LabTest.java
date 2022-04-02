import beans.Cat;
import dao.CatDAO;
import dao.CatDAOImpl;

import java.sql.SQLException;
import java.util.List;

public class LabTest {
    public static void main(String[] args) throws SQLException, InterruptedException {

        System.out.println("START");

        // DAO = Data Access Layer Objects
        CatDAO catDAO = new CatDAOImpl();

        List<Cat> catsList = catDAO.getAllCatsByName("Pitzi");
        System.out.println(catsList);

        List<Cat> catsListOver = catDAO.getAllCatsByWeightOver(3f);
        System.out.println(catsListOver);

        List<Cat> catsListByCityAndUnderWeight = catDAO.getAllCatsByCityAndByWeightUnder("HFA", 4f);
        System.out.println(catsListByCityAndUnderWeight);

        double avgWeight = catDAO.catsAvgWeight();
        System.out.println(avgWeight);

        int count = catDAO.count();
        System.out.println(count);




    }

}

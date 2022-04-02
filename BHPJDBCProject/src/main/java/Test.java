import beans.Cat;
import dao.CatDAO;
import dao.CatDAOImpl;
import db.DatabaseManager;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by kobis on 21 Mar, 2022
 */
public class Test {

    public static void main(String[] args) {
        System.out.println("START");

        // DAO = Data Access Layer Objects
        CatDAO catDAO = new CatDAOImpl();

        Cat c1 = new Cat("Mitzi",4.5f,"TLV");
        Cat c2 = new Cat("Pitzi",3.25f,"HFA");
        Cat c3 = new Cat("Litzi",2.35f,"TLV");
        Cat c4 = new Cat("Ditzi",8.57f,"HFA");
        Cat c5 = new Cat("Kitzi",3.5f,"HFA");
        Cat c6 = new Cat("Ditzi",9.58f,"TLV");
        Cat c7 = new Cat("Ritzi",8.95f,"JLM");
        Cat c8 = new Cat("Vitzi",5.85f,"JLM");
        Cat c9 = new Cat("Titzi",13.35f,"TLV");
        Cat c10 = new Cat("Qitzi",3.65f,"JLM");



        try {
            DatabaseManager.databaseStrategy();
            System.out.println("@@@@@@@@@@@@@@@@@@@@ Add Cats @@@@@@@@@@@@@@@@@@@@@@@@@");
            catDAO.addCat(c1);
            catDAO.addCat(c2);
            catDAO.addCat(c3);
            catDAO.addCat(c4);
            catDAO.addCat(c5);
            catDAO.addCat(c6);
            catDAO.addCat(c7);
            catDAO.addCat(c8);
            catDAO.addCat(c9);
            catDAO.addCat(c10);

            catDAO.findAll().forEach(System.out::println);

            System.out.println("@@@@@@@@@@@@@@@@@@@@ Update Cats @@@@@@@@@@@@@@@@@@@@@@@@@");
            c1.setName("Mitzush");
            catDAO.updateCat(1,c1);

            catDAO.findAll().forEach(System.out::println);

            System.out.println("@@@@@@@@@@@@@@@@@@@@ Delete Cats @@@@@@@@@@@@@@@@@@@@@@@@@");
            catDAO.deleteCat(2);

            catDAO.findAll().forEach(System.out::println);

            System.out.println("@@@@@@@@@@@@@@@@@@@@ Get All Cats @@@@@@@@@@@@@@@@@@@@@@@@@");
            catDAO.findAll().forEach(System.out::println);

            System.out.println("@@@@@@@@@@@@@@@@@@@@ Get Single Cats @@@@@@@@@@@@@@@@@@@@@");
            System.out.println(catDAO.findById(3));

            System.out.println("@@@@@@@@@@@@@@@@@@@@ Is Exist By Id @@@@@@@@@@@@@@@@@@@@@@@@@");

            System.out.println(catDAO.isCatExist(3));
            System.out.println(catDAO.isCatExist(300));
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("END");
    }
}

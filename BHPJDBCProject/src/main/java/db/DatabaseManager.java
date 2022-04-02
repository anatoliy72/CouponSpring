package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Created by kobis on 21 Mar, 2022
 */
public class DatabaseManager {



    private static final String CREATE_SCHEMA = "create schema animals";
    private static final String DROP_SCHEMA = "drop schema animals";
    private static final String CREATE_TABLE_CATS = "CREATE TABLE `animals`.`cats` (\n" +
            "  `id` INT NOT NULL AUTO_INCREMENT,\n" +
            "  `name` VARCHAR(45) NOT NULL,\n" +
            "  `weight` DOUBLE NOT NULL,\n" +
            "  `city` VARCHAR(45) NOT NULL,\n" +
            "  PRIMARY KEY (`id`));";

    public static void databaseStrategy() throws SQLException, InterruptedException {
        try {
            JDBCUtils.execute(DROP_SCHEMA);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        JDBCUtils.execute(CREATE_SCHEMA);
        JDBCUtils.execute(CREATE_TABLE_CATS);
    }


}

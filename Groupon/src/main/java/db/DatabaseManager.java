package db;

import java.sql.SQLException;

public class DatabaseManager {

    private static final String CREATE_SCHEMA = "create schema groupon";
    private static final String DROP_SCHEMA = "drop schema groupon";

    private static final String CREATE_TABLE_CATEGORIES = "CREATE TABLE `groupon`.`categories` (\n" +
            "  `id` int(11) NOT NULL AUTO_INCREMENT,\n" +
            "  `name` varchar(200) NOT NULL,\n" +
            "  PRIMARY KEY (`id`)\n" +
            ") ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;";

    private static final String CREATE_TABLE_COMPANIES = "CREATE TABLE `groupon`.`companies` (\n" +
            "  `id` int(11) NOT NULL AUTO_INCREMENT,\n" +
            "  `name` varchar(100) NOT NULL,\n" +
            "  `email` varchar(100) NOT NULL,\n" +
            "  `password` varchar(25) DEFAULT NULL,\n" +
            "  PRIMARY KEY (`id`)\n" +
            ") ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;";

    private static final String CREATE_TABLE_COUPONS = "CREATE TABLE `groupon`.`coupons` (\n" +
            "  `id` int(11) NOT NULL AUTO_INCREMENT,\n" +
            "  `company_id` int(11) NOT NULL,\n" +
            "  `category_id` int(11) NOT NULL,\n" +
            "  `title` varchar(200) NOT NULL,\n" +
            "  `description` varchar(500) NOT NULL,\n" +
            "  `start_date` date NOT NULL,\n" +
            "  `end_date` date NOT NULL,\n" +
            "  `amount` int(11) DEFAULT '0',\n" +
            "  `price` double DEFAULT '0',\n" +
            "  `image` varchar(1000) DEFAULT NULL,\n" +
            "  PRIMARY KEY (`id`),\n" +
            "  KEY `company_id_idx` (`company_id`),\n" +
            "  KEY `category_id_idx` (`category_id`),\n" +
            "  CONSTRAINT `category_id` FOREIGN KEY (`category_id`) REFERENCES `categories` (`id`),\n" +
            "  CONSTRAINT `company_id` FOREIGN KEY (`company_id`) REFERENCES `companies` (`id`)\n" +
            ") ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;";

    private static final String CREATE_TABLE_CUSTOMERS = "CREATE TABLE `groupon`.`customers` (\n" +
            "  `id` int(11) NOT NULL AUTO_INCREMENT,\n" +
            "  `firstName` varchar(45) DEFAULT NULL,\n" +
            "  `lastName` varchar(45) DEFAULT NULL,\n" +
            "  `email` varchar(100) DEFAULT NULL,\n" +
            "  `password` varchar(20) DEFAULT NULL,\n" +
            "  PRIMARY KEY (`id`)\n" +
            ") ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;\n";

    private static final String CREATE_TABLE_CUSTOMERS_VS_COUPONS = "CREATE TABLE `groupon`.`customers_vs_coupons` (\n" +
            "  `customer_id` int(11) NOT NULL,\n" +
            "  `coupon_id` int(11) NOT NULL,\n" +
            "  PRIMARY KEY (`customer_id`,`coupon_id`),\n" +
            "  KEY `coupon_id_idx` (`coupon_id`),\n" +
            "  CONSTRAINT `coupon_id` FOREIGN KEY (`coupon_id`) REFERENCES `coupons` (`id`),\n" +
            "  CONSTRAINT `customer_id` FOREIGN KEY (`customer_id`) REFERENCES `customers` (`id`)\n" +
            ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;";

    public static void databaseStrategy() throws InterruptedException, SQLException {
        try {
            JDBCUtils.execute(DROP_SCHEMA);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        JDBCUtils.execute(CREATE_SCHEMA);
        JDBCUtils.execute(CREATE_TABLE_CATEGORIES);
        JDBCUtils.execute(CREATE_TABLE_COMPANIES);
        JDBCUtils.execute(CREATE_TABLE_COUPONS);
        JDBCUtils.execute(CREATE_TABLE_CUSTOMERS);
        JDBCUtils.execute(CREATE_TABLE_CUSTOMERS_VS_COUPONS);
    }
}

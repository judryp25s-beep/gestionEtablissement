package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class UtilDB {

    public static Connection getConnection() throws Exception {

        String url = "jdbc:mysql://localhost:3306/etabs";
        String user = "root";
        String pwd = "";
        String driver = "com.mysql.cj.jdbc.Driver";
        try {

            Class.forName(driver);
            Connection C = DriverManager.getConnection(url, user, pwd);
            return C;

        } catch (Exception e) {
            throw e;
        }
    
    }

}

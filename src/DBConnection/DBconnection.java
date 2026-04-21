package DBConnection;

import java.sql.Connection;
import java.sql.DriverAction;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {

    public static Connection getConnection(){

        Connection connection = null;

        try {
             connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/jdbc", "root", "ZakiKH@123"

            );

        } catch (SQLException e){

            System.out.println("Failed to Connect with db");
        }
        return connection;
    }

}

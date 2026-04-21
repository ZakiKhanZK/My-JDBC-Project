package table;

import DBConnection.DBconnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class EmployeesTable {

    public static void main(String[] args) throws SQLException {


        Connection connection = DBconnection.getConnection();

        Statement statement = connection.createStatement();

        String query = " CREATE TABLE Employee (\n" +
                "    id INT AUTO_INCREMENT PRIMARY KEY,\n" +
                "    name VARCHAR(50),\n" +
                "    age INT,\n" +
                "    salary DOUBLE,\n" +
                "    dept_id INT,\n" +
                "    FOREIGN KEY (dept_id) REFERENCES Department(id)\n" +
                ");";
        int i = statement.executeUpdate(query);


        System.out.println("Response from Mysql : " + i);

        System.out.println("Table created successfully!");
    }
}



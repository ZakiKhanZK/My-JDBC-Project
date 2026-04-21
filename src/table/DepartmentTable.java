package table;

import DBConnection.DBconnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DepartmentTable {


        public static void main(String[] args) throws SQLException {

            Connection connection = DBconnection.getConnection();

            Statement statement = connection.createStatement();
            String query = " CREATE TABLE Department (\n" +
                    "    id INT AUTO_INCREMENT PRIMARY KEY,\n" +
                    "    name VARCHAR(50)\n" +
                    ");";
            int i = statement.executeUpdate(query);

            System.out.println("Response from Mysql : " + i);


            System.out.println("Table created successfully!");


        }
    }

package DepartmentDAO;

import DBConnection.DBconnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DepartmentDAO {


    public void addDepartment(String deptname) throws SQLException {

    Connection connection = DBconnection.getConnection();

    String query = "INSERT INTO Department (name) values (?);";

    PreparedStatement preparedStatement = connection.prepareStatement(query);


    preparedStatement.setString(1, deptname);

    int rows = preparedStatement.executeUpdate();

    System.out.println("Record Inserted Successfully!");


}

public void UpdateDepartent(int id, String deptname) throws SQLException {

    Connection connection = DBconnection.getConnection();

    String query = "UPDATE Department SET name = ? WHERE id = ?";

    PreparedStatement preparedStatement = connection.prepareStatement(query);

    preparedStatement.setString(1, deptname);
    preparedStatement.setInt(2, id);

    int rows = preparedStatement.executeUpdate();

    System.out.println("Record Successfully Updated");


}

public static void main (String [] arg){

        int age = 36;
    System.out.println(age);

}

}

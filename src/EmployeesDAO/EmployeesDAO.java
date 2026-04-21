package EmployeesDAO;

import DBConnection.DBconnection;

import javax.imageio.plugins.jpeg.JPEGImageReadParam;
import java.sql.*;
import java.util.Scanner;

public class EmployeesDAO {

    public void addEmployees(String empname, int empage, double empsalary, int deptid) throws SQLException {

        Connection connection = DBconnection.getConnection();

        String query = "INSERT INTO Employee (name, age, salary, dept_id) VALUES (?,?,?,?)";

        PreparedStatement preparedStatement = connection.prepareStatement(query);

        preparedStatement.setString(1,empname);
        preparedStatement.setInt(2,empage);
        preparedStatement.setDouble(3,empsalary);
        preparedStatement.setInt(4,deptid);

        int rows = preparedStatement.executeUpdate();

        System.out.println("Record Inserted Successfully");

    }

    public void ViewEmployees() throws SQLException {

        Connection connection = DBconnection.getConnection();

        String query = "SELECT e.name, age, salary, dept_id, d.name FROM Employee e \n" +
                "INNER JOIN Department d ON e.id = d.id;";

        Statement statement = connection.createStatement();

        ResultSet resultSet = statement.executeQuery(query);

        System.out.println("Name|"+"Age|" + " Salary |"+"Deptid| "+"DeptName|");

        while(resultSet.next()) {

            String name = resultSet.getString("name");
            int age = resultSet.getInt("age");
            double salary = resultSet.getDouble("salary");
            int deptid = resultSet.getInt("dept_id");
            String dptname = resultSet.getString("d.name");

            System.out.println(name + "|" + age +" | " + salary + "| " + deptid +"    |  " + dptname + "|");

        }
    }

            public void UpdateSalary(Double salary, String name) throws SQLException {

                Scanner scanner = new Scanner(System.in);
                System.out.println("Please Enter The Salary : ");
                Double newsalary = scanner.nextDouble();

                System.out.println("Please Enter The Name : ");
                String Empname = scanner.nextLine();

            Connection connection = DBconnection.getConnection();

            String query = "UPDATE Employee SET salary = ? WHERE name = ?";

            PreparedStatement preparedStatement = connection.prepareStatement(query);

            preparedStatement.setDouble(1, salary);
            preparedStatement.setString(2, name);

            int rows = preparedStatement.executeUpdate();

                System.out.println("Record Successfully Update");

            }

            public void DeleteEmployee(int Empid) throws SQLException {

            Scanner scanner = new Scanner(System.in);

                int id = scanner.nextInt();

                Connection connection = DBconnection.getConnection();

                String query = "DELETE FROM Employee WHERE id = ?";

                PreparedStatement preparedStatement = connection.prepareStatement(query);

                preparedStatement.setInt(1, id);

                int rows = preparedStatement.executeUpdate();

                System.out.println("Record Successfully Deleted");

            }

            public void SearchEmployee(int Empid) throws SQLException {

        Scanner scanner = new Scanner(System.in);
                System.out.println("Please Enter The id : ");
                int id = scanner.nextInt();

                Connection connection = DBconnection.getConnection();

                String query = "SELECT * FROM Employee WHERE id = ?";

                Statement statement = connection.createStatement();

              ResultSet resultSet = statement.executeQuery(query);

              System.out.println("Name|"+"Age|" + " Salary |"+"Deptid| "+"DeptName|");

              while (resultSet.next()){

                  String name = resultSet.getString("name");
                   int age = resultSet.getInt("age");
                   Double salary = resultSet.getDouble("salary");
                   int deptid = resultSet.getInt("dept_id");

                  System.out.println("|" + name + "|" + age + "|" + salary + "|" + deptid + "|");
              }


            }

}

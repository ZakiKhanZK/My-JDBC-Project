import DepartmentDAO.DepartmentDAO;
import EmployeesDAO.EmployeesDAO;

//import java.lang.foreign .MemorySegment;
import java.sql.SQLException;
import java.util.Scanner;

public class MenuClass {

    public static void main(String [] arg) throws SQLException {

        Scanner scanner = new Scanner(System.in);
        DepartmentDAO Add = new DepartmentDAO();
        EmployeesDAO Test = new EmployeesDAO();

        System.out.println("1, AddDepartment");
        System.out.println("2, AddEmployee");
        System.out.println("3, View Employees");
        System.out.println("4, Update Salary");
        System.out.println("5, Delete Employee");
        System.out.println("6, Search Employee");

        System.out.println("Enter Number");

        int num = scanner.nextInt();


            switch (num) {
                case 1:
                    System.out.println("Please Enter DeptName : ");
                    String deptname = scanner.nextLine();
                    Add.addDepartment(deptname);
                    break;
                case 2:
                    scanner.nextLine();
                    System.out.println("Please Enter EmpName : ");
                    String empname = scanner.nextLine();

                    System.out.println("Please Enter Age : ");
                    int empage = scanner.nextInt();

                    System.out.println("Please Enter Salary : ");
                    Double empsalary = scanner.nextDouble();

                    System.out.println("Please Enter Deptid");
                    int deptid = scanner.nextInt();

                    Test.addEmployees(empname, empage, empsalary, deptid);
                    break;
                case 3:
                    Test.ViewEmployees();
                    break;
                case 4:
                    scanner.nextLine();
                    System.out.println("Please Enter Salary : ");
                    Double salary = scanner.nextDouble();

                    System.out.println("Please Enter Name : ");
                    String name = scanner.nextLine();
                    Test.UpdateSalary(salary, name);
                    break;
                case 5:
                    scanner.nextLine();
                    System.out.println("Please Enter Empid : ");
                    int id = scanner.nextInt();
                    Test.DeleteEmployee(id);
                    break;
                case 6:
                    scanner.nextLine();
                    System.out.println("Please Enter Empid : ");
                    int id1 = scanner.nextInt();
                    Test.SearchEmployee(id1);
                    break;

                default:
                    System.out.println("Invalid");


            }


//        DepartmentDAO departmentDAO = new DepartmentDAO();
//
//        System.out.println("Please Enter The Name : ");
//
//        String deptname = scanner.nextLine();
//
//        departmentDAO.addDepartment(deptname);

//            EmployeesDAO employeesDAO = new EmployeesDAO();
//            employeesDAO.UpdateSalary(30000.00,"Zaki");


//        EmployeesDAO emp = new EmployeesDAO();
//
//        employeesDAO.ViewEmployees("Finance");
        }

}

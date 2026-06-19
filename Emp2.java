package Libraries.JavaFolder;

import java.sql.*;
import java.util.Scanner;

public class Emp2 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/mit";
        String user = "root";
        String password = "root";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Connection Established Successfully");

            while (true) {

                System.out.println("\n===== EMPLOYEE MENU =====");
                System.out.println("1. Add Employee");
                System.out.println("2. Display Employees");
                System.out.println("3. Update Salary");
                System.out.println("4. Delete Employee");
                System.out.println("5. Display Column Details");
                System.out.println("6. Exit");

                System.out.print("Enter Choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        addEmployee(con);
                        break;

                    case 2:
                        displayEmployees(con);
                        break;

                    case 3:
                        updateSalary(con);
                        break;

                    case 4:
                        deleteEmployee(con);
                        break;

                    case 5:
                        displayColumnDetails(con);
                        break;

                    case 6:
                        con.close();
                        System.out.println("Program Ended");
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Add Employee
    static void addEmployee(Connection con) {

        try {

            System.out.print("Enter Employee ID: ");
            int emp_id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Job Role: ");
            String job_role = sc.nextLine();

            System.out.print("Enter Hire Date (yyyy-mm-dd): ");
            String hire_date = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();

            String query =
                    "INSERT INTO employee1(emp_id,name,job_role,hire_date,salary) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, emp_id);
            ps.setString(2, name);
            ps.setString(3, job_role);
            ps.setDate(4, Date.valueOf(hire_date));
            ps.setDouble(5, salary);

            int rows = ps.executeUpdate();

            System.out.println(rows + " Employee Added Successfully");

        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

    // Display Employees
    static void displayEmployees(Connection con) {

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM employee1");

            System.out.println("\n------------------------------------------------------------");
            System.out.println("EMP_ID\tNAME\tJOB_ROLE\tHIRE_DATE\tSALARY");
            System.out.println("------------------------------------------------------------");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("emp_id") + "\t" +
                        rs.getString("name") + "\t" +
                        rs.getString("job_role") + "\t" +
                        rs.getDate("hire_date") + "\t" +
                        rs.getDouble("salary"));
            }

        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

    // Update Salary
    static void updateSalary(Connection con) {

        try {

            System.out.print("Enter Employee ID: ");
            int emp_id = sc.nextInt();

            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE employee1 SET salary=? WHERE emp_id=?");

            ps.setDouble(1, salary);
            ps.setInt(2, emp_id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Salary Updated Successfully");
            else
                System.out.println("Employee Not Found");

        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

    // Delete Employee
    static void deleteEmployee(Connection con) {

        try {

            System.out.print("Enter Employee ID: ");
            int emp_id = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM employee1 WHERE emp_id=?");

            ps.setInt(1, emp_id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Employee Deleted Successfully");
            else
                System.out.println("Employee Not Found");

        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

    // Display Column Details
    static void displayColumnDetails(Connection con) {

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM employee1");

            ResultSetMetaData md = rs.getMetaData();

            int count = md.getColumnCount();

            System.out.println("\nCOLUMN DETAILS");
            System.out.println("--------------");

            for (int i = 1; i <= count; i++) {

                System.out.println(
                        md.getColumnName(i) +
                                " --> " +
                                md.getColumnTypeName(i));
            }

        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
}
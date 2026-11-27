package jdbc;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Employee_Insert {

    Dbconnection call = new Dbconnection();
    Connection conn = call.dbconnection();

    Scanner sc;

    public Employee_Insert(Scanner sc) {
        this.sc = sc;
    }

    String createdb = "CREATE DATABASE IF NOT EXISTS company_db";

    String create = "CREATE TABLE IF NOT EXISTS company_db.employee("
            + "emp_id INT PRIMARY KEY,"
            + "emp_name VARCHAR(50),"
            + "salary DOUBLE,"
            + "department VARCHAR(50))";

    String insert = "INSERT INTO company_db.employee"
            + "(emp_id,emp_name,salary,department) VALUES(?,?,?,?)";

    public void createdatabase() {
        try (Statement st = conn.createStatement()) {

            st.executeUpdate(createdb);
            System.out.println("Company database created successfully");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void createtable() {
        try (Statement st = conn.createStatement()) {

            st.executeUpdate(create);
            System.out.println("Employee table created successfully");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void insertemployee() {

        System.out.println("--- Add 3 Employee Details ---");

        try (PreparedStatement ps = conn.prepareStatement(insert)) {

            for (int i = 1; i <= 3; i++) {

                System.out.println("Enter employee " + i + " id:");
                int empid = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter employee name:");
                String empname = sc.nextLine();

                System.out.println("Enter salary:");
                double salary = sc.nextDouble();
                sc.nextLine();

                System.out.println("Enter department:");
                String department = sc.nextLine();

                ps.setInt(1, empid);
                ps.setString(2, empname);
                ps.setDouble(3, salary);
                ps.setString(4, department);

                int row = ps.executeUpdate();

                if (row == 1) {
                    System.out.println("Employee inserted successfully");
                    System.out.println("Employee ID: " + empid
                            + ", Employee Name: " + empname);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void closeConnection() {
        try {
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}

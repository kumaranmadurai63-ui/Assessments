package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Product_Insert{

    Dbconnection call = new Dbconnection();
    Connection conn = call.dbconnection();

    Scanner sc;

    public Product_Insert(Scanner sc) {
        this.sc = sc;
    }

    String createdb = "CREATE DATABASE IF NOT EXISTS shopping_db";

    String create = "CREATE TABLE IF NOT EXISTS shopping_db.product("
            + "product_id INT PRIMARY KEY,"
            + "product_name VARCHAR(100),"
            + "price DOUBLE,"
            + "quantity INT)";

    String insert = "INSERT INTO shopping_db.product"
            + "(product_id,product_name,price,quantity) VALUES(?,?,?,?)";

    public void createdatabase() {
        try (Statement st = conn.createStatement()) {

            st.executeUpdate(createdb);
            System.out.println("Shopping database created successfully");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void createtable() {
        try (Statement st = conn.createStatement()) {

            st.executeUpdate(create);
            System.out.println("Product table created successfully");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void insertproduct() {

        System.out.println("--- Add Product Details ---");

        System.out.println("Enter product id:");
        int productid = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter product name:");
        String productname = sc.nextLine();

        System.out.println("Enter product price:");
        double price = sc.nextDouble();

        System.out.println("Enter product quantity:");
        int quantity = sc.nextInt();
        sc.nextLine();

        try (PreparedStatement ps = conn.prepareStatement(insert)) {

            ps.setInt(1, productid);
            ps.setString(2, productname);
            ps.setDouble(3, price);
            ps.setInt(4, quantity);

            int row = ps.executeUpdate();

            if (row == 1) {
                System.out.println("Product added successfully");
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

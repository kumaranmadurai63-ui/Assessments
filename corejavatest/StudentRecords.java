package corejavatest;

import java.sql.*;

public class StudentRecords {

    public static void main(String[] args) {
    	// TODO Auto-generated method stub

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college",
                "root",
                "Kumaran@143"
            );

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM student");

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
            }

            con.close();

        }
        catch (Exception e) {

            System.out.println(e);
        }
    }
}
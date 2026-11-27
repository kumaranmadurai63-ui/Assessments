package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentInsert {

    Dbconnection call = new Dbconnection();
    Connection conn = call.dbconnection();

    String createdb = "CREATE DATABASE IF NOT EXISTS college_db";

    String create = "CREATE TABLE IF NOT EXISTS college_db.student("
            + "id INT PRIMARY KEY,"
            + "name VARCHAR(50),"
            + "age INT,"
            + "course VARCHAR(50))";

    String insert = "INSERT INTO college_db.student"
            + "(id,name,age,course) VALUES(?,?,?,?)";

    public void createdatabase() {
        try (Statement st = conn.createStatement()) {

            st.executeUpdate(createdb);
            System.out.println("College database created successfully");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void createtable() {
        try (Statement st = conn.createStatement()) {

            st.executeUpdate(create);
            System.out.println("Student table created successfully");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void insertstudent() {

        int ids[] = {1, 2, 3};
        String names[] = {"gopi", "Kumaran", "Priya"};
        int ages[] = {20, 21, 19};
        String courses[] = {"JavaDeveloper", "PythonDeveloper", "MernDeveloper"};

        try (PreparedStatement ps = conn.prepareStatement(insert)) {

            for (int i = 0; i < 3; i++) {

                ps.setInt(1, ids[i]);
                ps.setString(2, names[i]);
                ps.setInt(3, ages[i]);
                ps.setString(4, courses[i]);

                int row = ps.executeUpdate();

                if (row == 1) {
                    System.out.println(names[i] + " inserted successfully");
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
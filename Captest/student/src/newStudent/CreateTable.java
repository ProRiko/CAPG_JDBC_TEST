package newStudent;
import java.sql.*;
public class CreateTable {
    public static void main(String[] args) {
     
        String url = "jdbc:postgresql://localhost:5434/studentdetails";
        String username = "postgres";
        String password = "Ribhu@2602#";
        try (Connection con = DriverManager.getConnection(url, username, password);
             Statement st = con.createStatement()) {
            String query = "CREATE TABLE student (id INT PRIMARY KEY, name VARCHAR(50),email VARCHAR(100), age INT, phone NUMERIC(10) UNIQUE);";
            st.execute(query);
            System.out.println("Student Table Created successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
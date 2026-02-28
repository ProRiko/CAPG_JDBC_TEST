package newStudent;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewStudent {
    public static void main(String[] args) {
         
        String url = "jdbc:postgresql://localhost:5434/studentdetails";
        String username = "postgres";
        String password = "Ribhu@2602#";
        
        try (Connection con = DriverManager.getConnection(url, username, password);
             Statement st = con.createStatement()) {
            String query = "SELECT * FROM student;";
            ResultSet resultSet = st.executeQuery(query);
            
            while(resultSet.next()) {
                System.out.println(resultSet.getInt(1) + "   " + resultSet.getString(2) + "   " + resultSet.getString(3) + "  " + resultSet.getInt(4) + " " + resultSet.getLong(5));
            } 
            
        } catch (Exception e) { 
            e.printStackTrace();
        }
    }
}
package addStudent;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class insertStudent {
	public static void main(String[] args) throws ClassNotFoundException , SQLException {
		
		String url = "jdbc:postgresql://localhost:5434/studentdetails";
        String username = "postgres";
        String password = "Ribhu@2602#";
        try (Connection con = DriverManager.getConnection(url, username, password);
             Statement st = con.createStatement()){
        	String query="insert into student values(?,?,?,?,?);";
        	
        	
        	PreparedStatement ps  = con.prepareStatement(query);
        	ps.setInt(1, 20);
        	ps.setString(2, "pom");
        	ps.setString(3,"pom@abc.com");
        	ps.setInt(4,21);
        	ps.setLong(5,1234567890l);
        	
        	int update = ps.executeUpdate();
        	con.close();
            System.out.println("Values has been added");
        }
        catch (Exception e) {
        	e.printStackTrace();
        }
	}

}

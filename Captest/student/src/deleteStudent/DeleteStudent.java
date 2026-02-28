package deleteStudent;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteStudent {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		String url = "jdbc:postgresql://localhost:5434/studentdetails";
        String username = "postgres";
        String password = "Ribhu@2602#";
        try (Connection con = DriverManager.getConnection(url, username, password);
             Statement st = con.createStatement()){
        	String querry = "delete from student where id  = 10;";
        	int executed = st.executeUpdate(querry);
        	System.out.println(executed);
        	con.close();
        	System.out.println("Student is deleted");
        }
        catch(Exception e) {
        	e.printStackTrace();
        }
	}

}

package exception;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestSQLException {

	public static void main(String[] args) throws SQLException 
	{
		// TODO Auto-generated method stub

		String url = "jdbc:invalidDriver://localhost:3306/testdb";
		String user = "root";
		String password = "root";
		
		//this line will trigger SQLException
		try {
			System.out.println("connecting to database");
			Connection c = DriverManager.getConnection(url, user, password);
			System.out.println(c);
		}catch(SQLException e){
			System.out.println("Display msg");
			System.out.println("msg : "+e.getMessage());
		}
	}

}

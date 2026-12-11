package headspace;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnector {
	
	private static final String URL = "jdbc:mysql://localhost:3306/headspace";
	
	private static final String USER = "root";
	
	private static final String PASSWORD = "potter1993";
	
	public static Connection getConnection() {
		Connection connection = null;
		try {
			connection = DriverManager.getConnection(URL, USER, PASSWORD);
			System.out.println("Success: Connected to the HeadSpace database!");
		}catch (SQLException e) {
			System.out.println("Error: Datatbase connection failed.");
			e.printStackTrace();
		}
		return connection;
	}
	
	public static void main(String[] args) {
		getConnection();
	}

}

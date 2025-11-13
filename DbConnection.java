package BusResv;

import java.sql.*;

public class DbConnection {
	private static final String url = "jdbc:mysql://localhost:3306/busresv";
	private static final String userName = "root";
	private static final String passWord = "Keerthi7";
	
	public static Connection getconnection() throws SQLException{
		return DriverManager.getConnection(url,userName,passWord);
	}

}

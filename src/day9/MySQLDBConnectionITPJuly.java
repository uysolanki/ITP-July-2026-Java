package day9;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLDBConnectionITPJuly {

	static Connection connection =null;
	public static Connection getDBConnection() throws Exception
	{
		Class.forName("com.mysql.jdbc.Driver");    //8.0.33 "com.mysql.cj.jdbc.Driver"
		connection = DriverManager.getConnection(
		    "jdbc:mysql://127.0.0.1:3306/itpjuly2026", "root", ""
		);
		return connection;
	}
	
	public static void closeDBConnection() throws Exception
	{
		connection.close();
	}
	
}


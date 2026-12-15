package day9;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateTable {

	public static void main(String[] args)  throws Exception
	{
		try(
				Connection connection=MySQLDBConnectionITPJuly.getDBConnection();
				Statement st=connection.createStatement();
				)
		{
		
		String query="create table emp(\r\n"
				+ "eno int auto_increment,\r\n"
				+ "ename varchar(20) not null,\r\n"
				+ "salary double,\r\n"
				+ "primary key(eno))";
		
		st.execute(query);
		
		System.out.println("Table created");
		}
		catch(Exception  e)
		{
			
		}
		
	}

}

package day9;

import java.sql.Connection;
import java.sql.Statement;

public class PlatinumThreadDB2 {
public static void main(String[] args) {
	
	new Thread(()->{
		try(Connection connection=HikariDBConnectionPoolITPJuly.getDataSource().getConnection();
				Statement st=connection.createStatement();
			)
		{
		String query1="insert into emp(ename,salary) values('Chris1',1200.0)";
		String query2="insert into emp(ename,salary) values('David1',1100.0)";
		String query3="insert into emp(ename,salary) values('Elcid1',850.0)";
		String query4="insert into emp(ename,salary) values('Frank1',1000.0)";
		String query5="insert into emp(ename,salary) values('George1',900.0)";
		
		
		st.addBatch(query1);
		st.addBatch(query2);
		st.addBatch(query3);
		st.addBatch(query4);
		st.addBatch(query5);
		
		int rows[]=st.executeBatch();			
												
		if(rows.length>0)
		System.out.println(rows.length +" records Inserted");
		
		st.close();
		connection.close();
		}
		catch(Exception e1) {
			e1.printStackTrace();
		}
	}).start();
	
	
	new Thread(()->{
		try(Connection connection=HikariDBConnectionPoolITPJuly.getDataSource().getConnection();
				Statement st=connection.createStatement();
			)
		{
		String query1="insert into emp(ename,salary) values('Chris2',1200.0)";
		String query2="insert into emp(ename,salary) values('David2',1100.0)";
		String query3="insert into emp(ename,salary) values('Elcid2',850.0)";
		String query4="insert into emp(ename,salary) values('Frank2',1000.0)";
		String query5="insert into emp(ename,salary) values('George2',900.0)";
		
		
		st.addBatch(query1);
		st.addBatch(query2);
		st.addBatch(query3);
		st.addBatch(query4);
		st.addBatch(query5);
		
		int rows[]=st.executeBatch();			
												
		if(rows.length>0)
		System.out.println(rows.length +" records Inserted");
		
		st.close();
		connection.close();
		}
		catch(Exception e1) {
			e1.printStackTrace();
		}
	}).start();
}
}

package day9;

import java.sql.Connection;
import java.sql.Statement;

public class PlatinumThreadDB {
public static void main(String[] args) throws InterruptedException {
	
	
	
	Runnable thread1=()->{
		try(Connection connection=MySQLDBConnectionITPJuly.getDBConnection();
				Statement st=connection.createStatement();
			)
		{
		String query1="insert into emp(ename,salary) values('Chris3',1200.0)";
		String query2="insert into emp(ename,salary) values('David3',1100.0)";
		String query3="insert into emp(ename,salary) values('Elcid3',850.0)";
		String query4="insert into emp(ename,salary) values('Frank3',1000.0)";
		String query5="insert into emp(ename,salary) values('George3',900.0)";
		
		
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
	};
	
	Thread tx1=new Thread(thread1);
	tx1.start();
	tx1.join();
	
	Runnable thread2=()->{
		try(Connection connection=MySQLDBConnectionITPJuly.getDBConnection();
				Statement st=connection.createStatement();
			)
		{
		String query1="insert into emp(ename,salary) values('Chris4',1200.0)";
		String query2="insert into emp(ename,salary) values('David4',1100.0)";
		String query3="insert into emp(ename,salary) values('Elcid4',850.0)";
		String query4="insert into emp(ename,salary) values('Frank4',1000.0)";
		String query5="insert into emp(ename,salary) values('George4',900.0)";
		
		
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
	};
	
	Thread tx2=new Thread(thread2);
	tx2.start();
}
}

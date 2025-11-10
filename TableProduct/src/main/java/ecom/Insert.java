package ecom;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Insert {
	public static void main(String[] args) {
		String url = "jdbc:postgresql://localhost:5432/commerce";
		String username = "postgres";
		String password = "Vishnu@2525";
		String driver = "org.postgresql.Driver";
		
		try {
			Class.forName(driver);
			System.out.println("Driver loaded");
			
			Connection con = DriverManager.getConnection(url, username, password);
			System.out.println("Connection created");
			
			Statement stm = con.createStatement();			
			String query1 = "insert into product values(1, 'mobile', 22000, 'Poco x7 pro 8gb RAM/256gb Memory, Dimensity 84000', 5, 'Yes')";
			String query2 = "insert into product values(2, 'Shoes', 2000, 'Puma Running shoes', 10, 'Yes')";
			String query3 = "insert into product values(3, 'Watch', 9000, 'Titan t20 pro Water resistant', 0, 'No')";
			System.out.println("Statement created");
			
			stm.execute(query1);
			stm.execute(query2);
			stm.execute(query3);
			System.out.println("Query executed");
			
			con.close();
			System.out.println("Connection closed");
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}

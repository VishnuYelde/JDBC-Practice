package ecom;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Update {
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
			System.out.println("Statement created");
			
			String query = "update product set availability = 'Yes', units = 15 where id = 3";
			
			stm.execute(query);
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

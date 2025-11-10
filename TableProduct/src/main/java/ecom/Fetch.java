package ecom;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Fetch {
	public static void main(String[] args) {
		String url = "jdbc:postgresql://localhost:5432/commerce";
		String username = "postgres";
		String password = "Vishnu@2525";
		String driver = "org.postgresql.Driver";
		
		try {
			Class.forName(driver);
			System.out.println("Driver Created");
			
			Connection con = DriverManager.getConnection(url,username,password);
			System.out.println("Connection created");
			
			Statement stm = con.createStatement();
			System.out.println("Statement Created");
			String query = "select * from product";
			
			ResultSet rs = stm.executeQuery(query);
			while(rs.next()) {
				System.out.println("=====================Product Data====================");
				System.out.println("ID          : " + rs.getInt(1));
				System.out.println("Name        : " + rs.getString(2));
				System.out.println("Price       : " + rs.getInt(3));
				System.out.println("Discription : " + rs.getString(4));
				System.out.println("Units       : " + rs.getInt(5));
				System.out.println("Availability: " + rs.getString(6));
				System.out.println("=====================================================");
				
			}
			
			con.close();
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}

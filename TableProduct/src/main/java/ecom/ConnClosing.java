package ecom;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConnClosing {
	static String url = "jdbc:postgresql://localhost:5432/commerce?user=postgres&password=Vishnu@2525";
	static String driver = "org.postgresql.Driver";
	
	public static void main(String[] args) {
		try {
			Class.forName(driver);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		
		String query = "select * from grocery";
		try(Connection connection = DriverManager.getConnection(url);
				PreparedStatement pStatement = connection.prepareStatement(query);
				ResultSet rs = pStatement.executeQuery()){
			
			while(rs.next()) {
				
				System.out.println("===============Grocery Data============");
				System.out.println("ID: " + rs.getInt(1));
				System.out.println("Name: " + rs.getString(2));
				System.out.println("Price: " + rs.getInt(3));
				System.out.println("Quantity: " + rs.getInt(4));
				System.out.println("=======================================");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}

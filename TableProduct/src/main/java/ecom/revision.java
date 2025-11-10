package ecom;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class revision {
	static String url = "jdbc:postgresql://localhost:5432/commerce?user=postgres&password=Vishnu@2525";
	static String driver = "org.postgresql.Driver";
	
	static {
		try {
			Class.forName(driver);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	//Insert method
	public static void Insert(int id, String name, int price, int units) {
		String query = "insert into grocery values(?,?,?,?)";
		
		try(Connection connection = DriverManager.getConnection(url);
				PreparedStatement pStatement = connection.prepareStatement(query)){
			
			pStatement.setInt(1, id);
			pStatement.setString(2, name);
			pStatement.setInt(3, price);
			pStatement.setInt(4, units);
			
			int row = pStatement.executeUpdate();
			
			if (row > 0) {
				System.out.println(row + " rows inserted");
			}else {
				System.out.println("fail to insert");
			}
			
			connection.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	//Delete method
	public static void Delete(int id) {
		String query = "delete from grocery where id = ?";
		
		try(Connection connection = DriverManager.getConnection(url);
				PreparedStatement pStatement = connection.prepareStatement(query)){
			
			pStatement.setInt(1, id);
			
			int row = pStatement.executeUpdate();
			if (row > 0) {
				System.out.println(row + " rows deleted");
			} else {
				System.out.println("fail to delete");
			}
			
			connection.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	//Update method
	public static void Update(int id, int price, int units) {
		String query = "update grocery set price = ?, units = ? where id = ?";
		
		try(Connection connection = DriverManager.getConnection(url);
				PreparedStatement pStatement = connection.prepareStatement(query)){
			
			pStatement.setInt(1, price);
			pStatement.setInt(2, units);
			pStatement.setInt(3, id);
			
			int row = pStatement.executeUpdate();
			if (row > 0) {
				System.out.println(row + " rows updated");
			} else {
				System.out.println("fail to update");
			}
			
			connection.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	//FetchById method
	public static void FetchById(int id) {
		String query = "select * from grocery where id = ?";
		
		try(Connection connection = DriverManager.getConnection(url)){
			
			PreparedStatement pStatement = connection.prepareStatement(query);
			
			pStatement.setInt(1, id);
			
			ResultSet rs = pStatement.executeQuery();
			while (rs.next()) {
				System.out.println("=========================Grocery Data=======================");
				System.out.println("ID: "+ rs.getInt(1));
				System.out.println("Name: "+ rs.getString(2));
				System.out.println("Price: "+ rs.getInt(3));
				System.out.println("Quantity: "+ rs.getInt(4));
				System.out.println("============================================================");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	// FetchAll method
	public static void FetchAll() {
		String query = "select * from grocery";
		
		try {
			Connection connection = DriverManager.getConnection(url);
			Statement statement = connection.createStatement();
			
			ResultSet rs = statement.executeQuery(query);
			
			while(rs.next()) {
				
				System.out.println("========================Groceries Data======================");
				System.out.println("ID: "+ rs.getInt(1));
				System.out.println("Name: "+ rs.getString(2));
				System.out.println("Price: "+ rs.getInt(3));
				System.out.println("Quantity: "+ rs.getInt(4));
				System.out.println("============================================================");
			}
			
			connection.close();
			
		}catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	//Main method
	public static void main(String[] args) {
//		Insert(4, "onion", 30, 60);
//		Delete(4);
//		Update(2, 25, 47);
		FetchById(1);
		FetchAll();
	}
}

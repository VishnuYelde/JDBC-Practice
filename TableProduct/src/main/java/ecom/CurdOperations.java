package ecom;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CurdOperations {

	static String url = "jdbc:postgresql://localhost:5432/commerce";
	static String username = "postgres";
	static String password = "Vishnu@2525";
	static String driver = "org.postgresql.Driver";
	
	
	// Driver loading-----------------------------------------------------------------------------------------------------------------------------------------
	static {
		try {
			Class.forName(driver);
			System.out.println("Driver loaded");
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	// Fetch All method---------------------------------------------------------------------------------------------------------------------------------------
	public static void fetchAll() {
		
		String query = "select * from product order by id asc";
		
		try(Connection con = DriverManager.getConnection(url, username, password);
				Statement stm = con.createStatement();
				ResultSet rs = stm.executeQuery(query)){
			
			System.out.println("===============Product data=============");
			while (rs.next()) {
				System.out.println("Product ID  : "+ rs.getInt(1));
				System.out.println("Name        : "+ rs.getString(2));
				System.out.println("Price       : "+ rs.getInt(3));
				System.out.println("Description : "+ rs.getString(4));
				System.out.println("Units       : "+ rs.getInt(5));
				System.out.println("Availability: "+ rs.getString(6));
				System.out.println("========================================");
			}
			
			con.close();
			System.out.println("Connection closed");
			
		}catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	//Fetch By ID --------------------------------------------------------------------------------------------------------------------------------------------
	public static void fetchById(int id) {
		
		String query = "select * from product where id = " + id;
		
		try(Connection con = DriverManager.getConnection(url, username, password);
				Statement stm = con.createStatement();
				ResultSet rs = stm.executeQuery(query)){
			
			System.out.println("===============Products data==============================");
			while (rs.next()) {
				System.out.println("Product ID  : "+ rs.getInt(1));
				System.out.println("Name        : "+ rs.getString(2));
				System.out.println("Price       : "+ rs.getInt(3));
				System.out.println("Description : "+ rs.getString(4));
				System.out.println("Units       : "+ rs.getInt(5));
				System.out.println("Availability: "+ rs.getString(6));
				System.out.println("==========================================================");
			}
			
			con.close();
			System.out.println("Connection closed");
			
		}catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	//Delete method-------------------------------------------------------------------------------------------------------------------------------------------
	public static void Delete(int id) {
		
		String query = "delete from product where id = " + id;
		
		try (Connection con = DriverManager.getConnection(url, username, password);
				Statement stm = con.createStatement()){
			
			stm.execute(query);
			System.out.println("ID: "+id+ " Deleted Successfully");
			
			con.close();
			System.out.println("Connection closed");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	
	//Insert method-------------------------------------------------------------------------------------------------------------------------------------------
	public static void Insert(int id, String name, int price, String desc, int units, String avail) {
		String query = "insert into product (id, name, price, description, units, availability) values (?, ?, ?, ?, ?, ?)";
		
		try (Connection con = DriverManager.getConnection(url, username, password);
			 PreparedStatement pStatement = con.prepareStatement(query)) {
			
			pStatement.setInt(1, id);
			pStatement.setString(2, name);
			pStatement.setInt(3, price);
			pStatement.setString(4, desc);
			pStatement.setInt(5, units);
			pStatement.setString(6, avail);
			
			int rows = pStatement.executeUpdate();
			System.out.println(rows + " row inserted.");
			
			con.close();
			System.out.println("Connection closed");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	//Update method-------------------------------------------------------------------------------------------------------------------------------------------
	public static void Update(int id, int price, int units, String avail) {
		String query = "update product set price = ?, units = ?, availability = ? where id = ?";
		
		try(Connection con = DriverManager.getConnection(url, username, password);
				PreparedStatement pStatement = con.prepareStatement(query)) {
			
			pStatement.setInt(1,price);
			pStatement.setInt(2, units);
			pStatement.setString(3, avail);
			pStatement.setInt(4, id);
			
			if (pStatement.executeUpdate() > 0) {
				System.out.println("Product Updated Successfully");
			}else {
				System.out.println("No Product found with ID No: "+id);
			}
			
			con.close();
			System.out.println("Connection closed");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		System.out.println("main start");
//		fetchAll();
//		Delete(1);
//		fetchAll();
//		Insert(20,"Analog Watch",7000, "Rado R6", 50, "Yes");
//		fetchById(22);
//		Update(50, 15000, 16, "Yes");
		fetchById(20);
		System.out.println("main end");
	}
}

package com.mce.library;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import javax.print.DocFlavor.STRING;


public class LibrarianFunction {
	
	 static void searchBook() {


		 Scanner sc=new Scanner(System.in);
		 System.out.print("ENTER BOOK TITLE: ");
		 String book=sc.nextLine();
		 
		 String query ="select * from book where title=?";
		 
		 Connection con = ConnctionPool.getConnection();
			
			try {
				PreparedStatement ps = con.prepareStatement(query);
				ps.setString(1, book);
				ResultSet  rs=ps.executeQuery();
			
				
				if(rs.next()) {
					System.out.println("-------------------------------------------------");
					System.out.println("ID: "+ rs.getInt(1));
					System.out.println("TITLE: "+ rs.getString(2));
					System.out.println("AUTHOR: "+ rs.getString(3));
					System.out.println("AVAILABLE: "+ rs.getBoolean(4));
					System.out.println("REQUEST: "+ rs.getInt(5));
					System.out.println("----------------------------------------------------------");
				}else {
					System.out.println("BOOK DOES NOT AVAILABLE IN THE LAIBRARY.");
				}
			}catch(SQLException e) {
				e.printStackTrace();
			}
			ConnctionPool.returnConnection(con);
	 }
	 
	 static void addBook() {
		 Scanner sc = new Scanner(System.in);
		 String query1="select*from book where title=?";
		 String query="insert into book values(?,?,?,?)";
		 
		 System.out.print("CREATE ID OF BOOK :");
		 int id = sc.nextInt();
		 
		 sc.nextLine();
		 
		 System.out.print("ENTER THE BOOK NAME :");
		 String bookname=sc.nextLine();
		 
		 System.out.print("ENTER THE AUTHOR OF THE BOOK :");
		 String author = sc.nextLine();
		 
		Connection con = ConnctionPool.getConnection();
		
		try(PreparedStatement ps1= con.prepareStatement(query1)){
			
			ps1.setString(1, bookname);
			try(ResultSet rs = ps1.executeQuery()){
				if(rs.next()) {
					System.out.println("BOOK ALREADY EXISTS....");
				}else {
					PreparedStatement ps;
					try {
						ps = con.prepareStatement(query);
						ps.setInt(1, id);
						ps.setString(2, bookname);
						ps.setString(3, author);
						ps.setBoolean(4, true);
						
						
						int row = ps.executeUpdate();
						if(row>0) {
							System.out.println("BOOK ADDED SUCCESSFULLY.");
						}
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
		
		
	
	 }
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ConnctionPool.returnConnection(con);
	}
	 
	 static void listOfBook() {

		
		 
		 String query ="select * from book";
		 
		 Connection con = ConnctionPool.getConnection();
			
			try {
				Statement stmt = con.createStatement();
				
				stmt.execute(query);
				ResultSet  rs=stmt.getResultSet();
			
				
				while(rs.next()) {
					System.out.println("-------------------------------------------------");
					System.out.println("ID: "+ rs.getInt(1));
					System.out.println("TITLE: "+ rs.getString(2));
					System.out.println("AUTHOR: "+ rs.getString(3));
					System.out.println("AVAILABLE: "+ rs.getBoolean(4));
					System.out.println("REQUEST: "+ rs.getInt(5));
					System.out.println("----------------------------------------------------------");
				}
			}catch(SQLException e) {
				e.printStackTrace();
			}
			ConnctionPool.returnConnection(con);
	 }
		 
	 static void deleteBook() {

		 Scanner sc = new Scanner(System.in);
		 String query="select * from book where title=?";
		 String query1 = "delete from book where title=?";
		 
		 System.out.println("ENTER BOOK NAME YOU WANT TO DELETE: ");
		 String value= sc.nextLine();
		 
		 Connection con = ConnctionPool.getConnection();
		 
		 try {
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1, value);
			
			try(ResultSet rs= ps.executeQuery()){
				if(rs.next()) {
					PreparedStatement ps1=con.prepareStatement(query1);
					ps1.setString(1, value);
					
					int row = ps1.executeUpdate();
					
					if(row>0) {
						System.out.println("DELETED SUCCESSFULLY");
					}else {
						System.out.println("RECORD NOT FOUNDED");
					}
				}
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 ConnctionPool.returnConnection(con);
	 }
	 
	 static void seeRequest() {



		 String query="select * from book where request IS NOT NULL";
			
			Connection con=ConnctionPool.getConnection();
			try {
				Statement stmt=con.createStatement();
				stmt.execute(query);
				 ResultSet rs=stmt.getResultSet();
				 boolean flag=false;
				
					 while(rs.next()) {
						 flag=true;
						 System.out.println("------------------------------------------------------------");
							System.out.println("ID: "+ rs.getInt(1));
							System.out.println("TITLE: "+ rs.getString(2));
							System.out.println("AUTHOR: "+ rs.getString(3));
							System.out.println("AVAILABLE: "+ rs.getBoolean(4));
							System.out.println("REQUEST: "+ rs.getInt(5));
							System.out.println("----------------------------------------------------------");
					 }
					 if(!flag) {
						 System.out.println("RECORD NOT FOUNDED");
					 }
				 
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ConnctionPool.returnConnection(con);
	 }
	 
	 static void issueBook() {
		 String query="update book set request=null,available=false where available=true and request is not null";
		 
		 Connection con=ConnctionPool.getConnection();
		 
		 try {
			Statement stmt= con.createStatement();
			
			int row=stmt.executeUpdate(query);
			if(row>0) {
				System.out.println("ISSUED BOOK SUCCESSFULLY.");
			}
			else{
				System.out.println("TABLE HAS EMPTY REQUEST.");
			}
		 }catch(SQLException e) {
			 e.printStackTrace();
		 }
		 ConnctionPool.returnConnection(con);
	 }
}


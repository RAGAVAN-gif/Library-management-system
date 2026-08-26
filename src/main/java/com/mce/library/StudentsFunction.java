package com.mce.library;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class StudentsFunction {

	static void requestBook() {
		Scanner sc=new Scanner(System.in);
		String query1="update book set request=? where title=? and request IS NULL";
		System.out.print("ENTER THE TITLE OF BOOK ARE YOU WANT: ");
		String title=sc.nextLine();
		
		System.out.print("ENTER YOUR ID: ");
		int id=sc.nextInt();
		
		
		
		Connection con = ConnctionPool.getConnection();
		try {
			PreparedStatement ps=con.prepareStatement(query1);
			ps.setInt(1, id);
			ps.setString(2, title);
			
			
			
			int row = ps.executeUpdate();
			if(row>0) {
				System.out.println("REQUEST SUBMITTED.");
			}else {
				System.out.println("REQUEST NOT SUBMITTED DUE TO THE ANOTHER STUDENT SUBMITTED REQUEST.");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ConnctionPool.returnConnection(con);
		
	}
	static void returnBook() {
		String query ="update book set available=true where available = false";
		
		Connection con=ConnctionPool.getConnection();
		 
		 try {
			Statement stmt= con.createStatement();
			
			int row=stmt.executeUpdate(query);
			if(row>0) {
				System.out.println("RETURN BOOK SUCCESSFULLY.");
			}
			else{
				System.out.println("YOU HAVE AN PROBLEM TO RETURN BOOK.");
			}
		 }catch(SQLException e) {
			 e.printStackTrace();
		 }
		 ConnctionPool.returnConnection(con);
		
	}
	
}

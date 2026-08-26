package com.mce.library;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class CreateAccount {
	static void insertion() {
		Scanner sc= new Scanner(System.in);
	String query = "insert into users values(?,?,?,?,?,?,?)";	
	
	System.out.print("CREATE USER ID: ");
	int id= sc.nextInt();
	sc.nextLine();
	
	System.out.print("ENTER YOUR NAME:");
	String name = sc.nextLine();
	
	System.out.print("ENTER YOUR EMAIL_ID: ");
	String email = sc.nextLine();
	
	System.out.print("ENTER YOUR PHONE NUMBER: ");
	String phonenum = sc.nextLine();
	
	System.out.print("ENTER YOUR GENDER: ");
	String gender = sc.nextLine();
	
	System.out.print("CREATE A PASSWORD: ");
	String password = sc.nextLine();
	
	System.out.print("ENTER YOUR ROLE: ");
	String role = sc.nextLine();
	
	
	Connection con =ConnctionPool.getConnection();
	
	try(PreparedStatement ps = con.prepareStatement(query)){
		
		ps.setInt(1, id);
		ps.setString(2, name);
		ps.setString(3, email);
		ps.setString(4, phonenum);
		ps.setString(5, gender);
		ps.setString(6, password);
		ps.setString(7, role);
		
		int rows = ps.executeUpdate();
		if(rows>0) {
			System.out.println("ACCOUNT CREATED SUCCESSFUL.");
			System.out.println("ARE YOU ABLE TO LOGIN.");
		}
		
	} catch (SQLException e) {
		
		e.printStackTrace();
	}
	
	ConnctionPool.returnConnection(con);
	
	
		
	}




}



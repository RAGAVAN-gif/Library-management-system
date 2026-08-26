package com.mce.library;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Validation {
	
	
	static String validationUser(String name, String pass) {


		String key=null;
	
	
		
	
		String query="select * from users where name=? and password = ?";
	
		Connection con = ConnctionPool.getConnection();
	
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, name);
			ps.setString(2, pass);
			
			
		try(ResultSet rs = ps.executeQuery()){
			if(rs.next()) {
				key= "Allowed";
			}else {
				key= "INVALID USER NAME";
			}
			
		}
	} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ConnctionPool.returnConnection(con);
		return key;	
	}
	
	static String validUserRole(String role, String name, String pass) {
		
		Scanner sc = new Scanner(System.in);
		
		
	
		String query="select role from users where name=? and password = ?";
		
		Connection con = ConnctionPool.getConnection();
		
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, name);
			ps.setString(2, pass);
			ResultSet  rs=ps.executeQuery();
		
			
			if(rs.next()) {
				role=rs.getString("role");
				
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		
		ConnctionPool.returnConnection(con);
		return role;
		
		
	}
	


}

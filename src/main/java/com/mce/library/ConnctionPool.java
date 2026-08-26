package com.mce.library;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;

public class ConnctionPool {
	private static final int size= 5;
	private static String url = "jdbc:postgresql://localhost:5432/librarybase";
	private static String user = "postgres";
	private static String pasw= "root";
	private static ArrayList<Connection> pool = new ArrayList(size);
	static {
		
		for(int i =0; i<size; i++) {
			Connection con = createConnection();
			pool.add(con);
		}
	}
	private static Connection  createConnection() {
		Connection con = null;
		try {
			con= DriverManager.getConnection(url, user, pasw);
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return con;
	}
	public static Connection getConnection() {
		if(pool.size()>0) {
			return pool.remove(0);
		}else {
			return createConnection();
		}
	}
	public static void returnConnection(Connection con) {
		if(con!=null) {
			if(pool.size()<size) {
				pool.add(con);
			}else {
				try {
					con.close();
				} catch (SQLException e) {
					
					e.printStackTrace();
				}
			}
		}
	}
	
}

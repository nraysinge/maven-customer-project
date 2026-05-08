package com.tka.may_06;

import java.sql.Connection;
import java.sql.DriverManager;

public class MyDbConfg {

	private static Connection con = null;
	
	public static Connection getConnection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url = "jdbc:mySQL://localhost:3306/adv_java_b428";
			String user = "root"; //?create DatabaseIfNotExist=true";
			String pass = "Root";
			con = DriverManager.getConnection(url,user,pass);
			return con;
		}
		catch (Exception e) {
			System.out.println(e);
		}
		return con;
	}
}

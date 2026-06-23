package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class JdbcApp1 {

	public static void main(String[] args) {
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/totaldata","root","Sneha@122");
//			Statement st=con.createStatement();
//			int n=st.executeUpdate("insert into Studentss values (1,'Sneha',90)");
			
			PreparedStatement ps=con.prepareStatement("insert into Studentss values(?,?,?)");
			ps.setInt(1, 102);
			ps.setString(2,"Latha");
			ps.setInt(3, 56);
			int n=ps.executeUpdate();
			
			System.out.println(n+" rows affected...");
		}
		catch(Exception e)
		{
			System.out.println(e);
		}

	}

}

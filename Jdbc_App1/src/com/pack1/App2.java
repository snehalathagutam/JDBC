package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class App2 {

	public static void main(String[] args) {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/totaldata","root","Sneha@122");
			PreparedStatement ps=con.prepareStatement("Select * from Studentss ");
			ResultSet rs=ps.executeQuery();
			while(rs.next())
			{
				System.out.println(rs.getInt(1)+ " : " +rs.getString(2)+" : "+rs.getInt(3));
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}

}

package dao;
import java.sql.*;

public class DBConnection {
	public static Connection getConnection()
	{
		Connection con=null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/inventManDB","root","Luxlove1511.");
		}
		catch(Exception e)
		{}
		
		return con;
	}
}

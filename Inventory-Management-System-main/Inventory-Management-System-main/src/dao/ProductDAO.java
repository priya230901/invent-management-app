package dao;
import model.Product;
import java.util.*;
import java.sql.*;
public class ProductDAO {
	public void addProduct(Product p)
	{
	try {
		Connection con=DBConnection.getConnection();
		String query="insert into products(id,product_name,product_catogory,product_quantity,product_prize) values(?,?,?,?,?)";
		PreparedStatement pstmt=con.prepareStatement(query);
		pstmt.setInt(1, p.getId());
		pstmt.setString(2, p.getName());
		pstmt.setString(3, p.getCatogory());
		pstmt.setInt(4, p.getQuantity());
		pstmt.setDouble(5, p.getPrize());
		pstmt.executeUpdate();
		

	    }catch(Exception e) {}

    	}
	public List<Product> getAllProducts()
	{
		List<Product> list=new ArrayList<>();
		try {
			Connection con=DBConnection.getConnection();
			Statement st=con.createStatement();
			String query="select * from products";
			ResultSet rs=st.executeQuery(query);
			while(rs.next())
			{
				Product p=new Product(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getInt(4),rs.getDouble(5));
				list.add(p);
		     }
		   }catch(Exception e) {}
		return list;
	}
	public void updateProduct(Product p)
	{
		try {
			Connection con=DBConnection.getConnection();
			String query="UPDATE products SET product_name=?,product_catogory=?,product_quantity=?,product_prize=? WHERE id=?";
			PreparedStatement pstmt=con.prepareStatement(query);
			pstmt.setString(1, p.getName());
			pstmt.setString(2, p.getCatogory());
			pstmt.setInt(3, p.getQuantity());
			pstmt.setDouble(4, p.getPrize());
			pstmt.setInt(5, p.getId());
			pstmt.executeUpdate();
		
	
		}catch(Exception e) {}
	}
	public void deletProduct(int id)
	{
		try {
			Connection con=DBConnection.getConnection();
			String query="DELETE FROM products WHERE id=?";
			PreparedStatement pstmt=con.prepareStatement(query);
			pstmt.setInt(1, id);
			pstmt.executeUpdate();
		
			
	
	
		}catch(Exception e) {}

	}
	public void serchProduct(int id)
	{
		try {
			Connection con=DBConnection.getConnection();
			String query="Select * FROM products WHERE id=?";
			PreparedStatement pstmt=con.prepareStatement(query);
			pstmt.setInt(1, id);
			ResultSet rs=pstmt.executeQuery();
			if(rs.next())
			{
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getDouble(5));
			}
			else
			{
			System.out.print("error:product not found");
		    }
		}catch(Exception e) {}
	}

}

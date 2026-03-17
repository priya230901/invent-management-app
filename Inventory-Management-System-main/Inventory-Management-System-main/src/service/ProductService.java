package service;
import dao.ProductDAO;
import model.Product;
import java.util.*;
public class ProductService {
	ProductDAO dao=new ProductDAO();
	public void addProduct(Product p)
	{
		dao.addProduct(p);
	}
	public List<Product> showProduct()
	{
		return dao.getAllProducts();
	}
	public void updateProduct(Product p) {
		
	    dao.updateProduct(p);
	}

	public void deleteProduct(int id) {
	    dao.deletProduct(id);
	}

	public void searchProduct(int id) {
	    dao.serchProduct(id);
	}
}

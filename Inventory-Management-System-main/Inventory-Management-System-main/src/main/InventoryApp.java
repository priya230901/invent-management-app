package main;
import model.Product;
import service.ProductService;
import java.util.*;
public class InventoryApp {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		ProductService obj=new ProductService();
		while(true)
		{
			System.out.println("\n\n************************************");
		    System.out.println("      INVENTORY MANAGEMENT SYSTEM");
		    System.out.println("************************************");
			System.out.print("\n1.Add Product");
			System.out.print("\n2.Show All Product");
			System.out.print("\n3.Update a Product");
			System.out.print("\n4.Delete Product");
			System.out.print("\n5.Search Product");
			System.out.print("\n6.Exit\n");
			System.out.println("\n___________________________________");
			
			System.out.print("\n\nenter youre choise: ");
			int choice=s.nextInt();
			
			switch(choice)
			{
			case 1:
				System.out.println("\n====================================");
			    System.out.println("            ADD NEW PRODUCT           ");
			    System.out.println("====================================\n");
				System.out.print("Enter youre product ID: ");
				int id=s.nextInt();
				s.nextLine();
				System.out.print("Enter youre product name: ");
				String name=s.nextLine();
				System.out.print("Enter youre product catogory: ");
				String catogory=s.nextLine();
				System.out.print("Enter youre product quantity: ");
				int quantity=s.nextInt();
				System.out.print("Enter youre product prize: ");
				double prize=s.nextDouble();
				
				Product p=new Product(id,name,catogory,quantity,prize);
				obj.addProduct(p);
				System.out.println("\n\nSUCCESS: Item added to inventory");
			    System.out.println("\n====================================\n");
				break;
				
			case 2:
				System.out.println("\n=============================================================");
			    System.out.println("                         PRODUCTS PRESENT                      ");
			    System.out.println("=============================================================\n\n");
				System.out.println("\nID\tNAME\t\t\tCAT\t\tQTY\tPRICE"); 
			    System.out.println("-------------------------------------------------------------");
                List<Product> products = obj.showProduct();
                for (Product pro : products) {
                    System.out.println( pro.getId() + "\t" +pro.getName()+ "\t\t"+pro.getCatogory() +"\t\t"+pro.getQuantity()+ "\t" +pro.getPrize());
                    System.out.println("-------------------------------------------------------------");
                }
                System.out.println("\n=============================================================\n");
                break;
                
			case 3:
				System.out.println("\n====================================");
			    System.out.println("             PRODUCT UPDATE           ");
			    System.out.println("====================================\n\n");
				System.out.print("Enter youre product ID: ");
				int id1=s.nextInt();
				s.nextLine();
				System.out.print("Enter youre product name: ");
				String name1=s.nextLine();
				System.out.print("Enter youre product catogory: ");
				String catogory1=s.nextLine();
				System.out.print("Enter youre product quantity: ");
				int quantity1=s.nextInt();
				System.out.print("Enter youre product prize: ");
				double prize1=s.nextDouble();
				
				Product q=new Product(id1,name1,catogory1,quantity1,prize1);
				obj.updateProduct(q);
				System.out.println("\n\nSUCCESS: Item has been updated");
			    System.out.println("\n====================================\n");
				break;
				
			case 4:
				System.out.println("\n====================================");
			    System.out.println("             PRODUCT DELETE           ");
			    System.out.println("====================================\n\n");
				System.out.print("Enter ID to delete: ");
				int did = s.nextInt();
				obj.deleteProduct(did);
				System.out.println("\n\nSUCCESS: Item has been deleted :(");
			    System.out.println("\n====================================\n");
				break;
				
			case 5:
				System.out.println("\n=============================================================");
			    System.out.println("                           PRODUCT SESRCH                      ");
			    System.out.println("=============================================================\n\n");
				System.out.print("Enter ID to delete: ");
				int di = s.nextInt();
				System.out.println("\nID\tNAME\t\t\tCAT\t\tQTY\tPRICE"); 
			    System.out.println("-------------------------------------------------------------");
				obj.searchProduct(di);
				System.out.println("-------------------------------------------------------------");
			    System.out.println("\n\n=============================================================\n");
				break;
				
			case 6:
				System.exit(0);
			}
		}
	}
}

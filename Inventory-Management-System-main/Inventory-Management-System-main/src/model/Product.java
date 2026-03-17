package model;

public class Product {
	
private int id;
private String product_name;
private String product_catogory;
private int product_quantity;
private double product_prize;


public Product()
{}


public Product(int id,String product_name,String product_catogory,int  product_quantity,double product_prize)
{
this.id=id;
this.product_name=product_name;
this.product_catogory=product_catogory;
this.product_quantity=product_quantity;
this.product_prize=product_prize;
}


public int getId() {return id;}
public String getName() {return product_name;}
public String getCatogory() {return product_catogory;}
public int getQuantity() {return product_quantity;}
public double getPrize() {return product_prize;}


public void setId(int id) {this.id=id;}
public void setName(String product_name) {this.product_name=product_name;}
public void setCatogory(String product_catogory) {this.product_catogory=product_catogory;}
public void setQuantity(int product_quantity) {this.product_quantity=product_quantity;}
public void setPrize(double product_prize){this.product_prize=product_prize;}
}

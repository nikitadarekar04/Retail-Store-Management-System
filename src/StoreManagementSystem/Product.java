package StoreManagementSystem;

public class Product {

	int ID;
	String Name;
	String Category;
	double Price;
	int qty;
	
	public Product(int iD, String name, String category, double price, int qty) {
		
		this.ID = iD;
		this.Name = name;
		this.Category = category;
		this.Price = price;
		this.qty = qty;
	}
	
	double getTexRate() {
		if(this.Category.equalsIgnoreCase("Electronics"))
		{
			return 0.18;
		}
		else if(this.Category.equalsIgnoreCase("Groxeries"))
		{
			return 0.05;
		}
		else if(this.Category.equalsIgnoreCase("Clothing"))
		{
			return 0.12;
		}
		else 
		{
			return 0.10;
		}
		
	}
	
	
}

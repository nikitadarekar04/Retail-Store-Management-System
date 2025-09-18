package StoreManagementSystem;

public class TestProduct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Product p1=new Product(1,"Laptop","Electronics",50000,5);
         Product p2=new Product(2,"Jeans","Clothing",1200,10);
         Product p3=new Product(3,"rice","Groceries",500,20);
         
         p1.getTexRate();
         
         Customer c1=new Customer("Nikita","Gold");
         Bill b1=new Bill();
         b1.AddToCard(p1, 3);
         b1.AddToCard(p2, 3);
         b1.AddToCard(p3, 2);
         b1.getPayment(c1);
         
         System.out.println("============================================================================");
         Customer c2=new Customer("Yogita","silver");
         Bill b2=new Bill();
         b2.AddToCard(p1, 3);
         b2.AddToCard(p2, 3);
         b2.AddToCard(p3, 2);
         b2.getPayment(c2);
	}

}

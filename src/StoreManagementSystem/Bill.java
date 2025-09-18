package StoreManagementSystem;

public class Bill {
	
	
	double Subtotal=0;
	double totalTax=0;
	
	double AddToCard(Product p ,int qty)
	{
		if(qty<=p.qty)
		{
			double cost= p.Price*qty;
			double Tax=cost*p.getTexRate();
			Subtotal +=cost;
			totalTax +=Tax;
			p.qty -=qty;
			System.out.println("Name "+p.Name+"   qty="+qty);
		}
		else
		{
			System.out.println("Product is out of stock");
		}
	return 0;
	}
	void getPayment(Customer cust) {
		
		double discount= Subtotal*cust.getMemberShip();
		double finalBill= Subtotal- discount + totalTax;
		
		System.out.println("Name= "+cust.Name);
		System.out.println("MembarShip= "+cust.MemberShip);
		System.out.println("Tax= "+totalTax);
		System.out.println("Discount= "+discount);
		System.out.println("FinalBill= "+finalBill);
		
		
		
	}
	
}

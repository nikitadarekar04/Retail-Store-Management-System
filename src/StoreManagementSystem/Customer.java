package StoreManagementSystem;

public class Customer {

	String Name;
	String MemberShip;
	public Customer(String name, String memberShip) {
		
		this.Name = name;
		this.MemberShip = memberShip;
	}
	
	double getMemberShip() {
		if(this.MemberShip.equalsIgnoreCase("GOlD"))
		{
			return 0.10;
		}
		else if(this.MemberShip.equalsIgnoreCase("SILVER"))
		{
			return 0.05;
		}
		else if(this.MemberShip.equalsIgnoreCase("REGULAR"))
		{
			return 0;
		}
		else
		{
			System.out.println("Please Enter Valid MemberShip");
			return 0;
		}
			
		
	}
	
}

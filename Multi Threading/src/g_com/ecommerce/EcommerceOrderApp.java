package g_com.ecommerce;

public class EcommerceOrderApp 
{
	public static void main(String[] args) throws InterruptedException 
	{
		String username = "Aniket";
		String mailId = "ani@gmail.com";
		String productName = "Mobile";
		double productPrice = 90000;
		int quantity = 3;
		int pincode = 510000;
		String city = "Pune";
		String state = "Maharashtra";
		
		
		UserVerification user = new UserVerification(username, mailId);
		ProductSearch search = new ProductSearch(productName);
		StockCheck stock = new StockCheck(quantity);
		OrderPlacement placement = new OrderPlacement();
		Payment pay = new Payment(quantity, productPrice);
		AddressValidation address = new AddressValidation(pincode, city, state);
		Packing packing = new Packing();
		Delivery del = new Delivery();
		
		
		user.start();
		
		search.start();
		stock.start();
		
		search.join();
		stock.join();
		
		user.join();
		
		placement.start();
		placement.join();
		
		pay.start();
		address.start();
		
		pay.join();
		address.join();
		
		packing.start();
		packing.join();
		
		del.start();
		del.join();
		
		IO.println("\n------Order Summary------");
		IO.println("Username : "+username);
		IO.println("Product  : "+productName);
		IO.println("Price    : "+productPrice);
		IO.println("Quantity : "+quantity);
		IO.println("Address  : "+city+", "+state);
	}
}

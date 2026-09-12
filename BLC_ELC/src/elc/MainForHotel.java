package elc;

public class MainForHotel {
	public static void main()
	{
		String custName = IO.readln("Enter Customer Name : ");
		String hotelName = IO.readln("Enter Hotel Name : ");
		Double roomRate = Double.parseDouble(IO.readln("Enter Room-Rate per day : "));
		int numOfDays = Integer.parseInt(IO.readln("Enter Number of days Stayed : "));
		
		double totBill = blc.Hotel.calculateTotalAmount(roomRate, numOfDays);
		
		double finalPaybleAmount = blc.Hotel.calculateDiscountedAmount(numOfDays, totBill);
		
		IO.println("\n----- HOTEL BOOKING SUMMARY -----\n");
		IO.println("Customer Name : "+custName);
		IO.println("Hotel Name : "+hotelName);
		IO.println("Room Rate (per day) : "+roomRate);
		IO.println("Days Stayed : "+numOfDays);
		IO.println("Total Amount : "+totBill);
		IO.println("Amount after Discount : "+finalPaybleAmount);
		IO.println("You saved : "+(totBill - finalPaybleAmount));
		IO.println("\nThank you "+custName+" for visiting..!! Love from "+hotelName+" and Team..!");
		
	}
}

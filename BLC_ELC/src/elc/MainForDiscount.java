package elc;

import java.util.Scanner;

public class MainForDiscount {
	public static void main()
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Customer Name :");
		String custName = sc.nextLine();
		
		System.out.print("Enter your bill :");
		double bill = sc.nextDouble();
		
		double finalBill = blc.Discount.calculateDiscount(bill);
		
		System.out.println("Customer Name : "+custName);
		System.out.println("Original Bill : "+bill);
		System.out.println("Amount Payable after Discount : "+finalBill);
		System.out.println("You saved : "+(bill - finalBill));
	}
}

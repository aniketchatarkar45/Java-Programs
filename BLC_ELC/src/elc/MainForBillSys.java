package elc;

import blc.BillSystem;   //Imported BLC Package class.

import java.util.Scanner;

public class MainForBillSys {
	public static void main()
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Customer Name :");
		
		String name = sc.nextLine();
		
		System.out.print("Enter number of items :");
		int numOfItems = sc.nextInt();
		
		double [] itemPrice = new double[numOfItems];
		
		for(int i=0; i<numOfItems; i++)
		{
			System.out.print("Enter Price of Item-"+(i+1)+" : ");
			itemPrice[i] = sc.nextDouble();
		}
		
		double totalBill = BillSystem.calculateBill(itemPrice);
		
		System.out.println("Your name is : "+name.toUpperCase());
		System.out.println("Your total bill is : "+totalBill);
	}
}

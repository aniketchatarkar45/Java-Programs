package elc;

import java.util.Scanner;

import blc.ElectricityBill;

public class MainForElectricityBill {
	public static void main()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter units : ");
		int units = sc.nextInt();
		
		ElectricityBill.calculateBill(units);
	}
}

package elc;

import java.util.Scanner;

public class MainForReverseNum 
{
	public static void main()
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number : ");
		int number = sc.nextInt();
		
		if(number <= 0)
		{
			System.err.println("Invalid number.");
			System.exit(0);
		}
		
		int rev = blc.ReverseNumber.reverse(number);
		
		System.out.println("Reverse Of a "+number+" is = "+rev);		
	}
}

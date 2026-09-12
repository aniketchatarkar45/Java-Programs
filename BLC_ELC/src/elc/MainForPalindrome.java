package elc;

import java.util.Scanner;

public class MainForPalindrome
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
		
		boolean palindrome = blc.PalindromeNumber.palindrome(number);
		
		System.out.println("Is "+number+" Palindrome number = "+palindrome);		
	}
}

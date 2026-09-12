package blc;

public class PalindromeNumber 
{
	public static boolean palindrome(int num)
	{
		int original = num;
		
		int reverse = 0;
		
		while(num != 0)
		{
			int digit = num % 10;
			reverse = (reverse * 10) + digit;
			num = num / 10;
		}
		
		return (reverse == original);
	}
	
}

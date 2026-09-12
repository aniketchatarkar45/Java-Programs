package elc;

import blc.SumOfDigits;

public class MainForSumOfD {
	void main()
	{
		int number = Integer.parseInt(IO.readln("Enter Number : "));

		int res = SumOfDigits.sumOfAllDigits(number);
		IO.println("Sum of "+number+" is = "+res);
	}
}

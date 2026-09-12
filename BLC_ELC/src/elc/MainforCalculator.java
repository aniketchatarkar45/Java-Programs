package elc;

import java.util.Scanner;

public class MainforCalculator {
	public static void main()
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a First number : ");
		int num1 = sc.nextInt();
		
		System.out.print("Enter a Second number : ");
		int num2 = sc.nextInt();
		
		int sum = blc.Calculator.add(num1, num2);
		int sub = blc.Calculator.sub(num1, num2);
		int prod = blc.Calculator.mul(num1, num2);
		int div = blc.Calculator.div(num1, num2);
		
		System.out.println("Sum of "+num1+" and "+num2+" is = " +sum);
		System.out.println("Subtraction of "+num1+" and "+num2+" is = " +sub);
		System.out.println("Product of "+num1+" and "+num2+" is = " +prod);
	
		
		if(num2 != 0)
		{
			System.out.println("Division of "+num1+" and "+num2+" is = " +div);
		}
		else
		{
			System.out.println("Divison by zero is not possible.");
		}
	}
}

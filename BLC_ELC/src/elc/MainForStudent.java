package elc;

import java.util.Scanner;

public class MainForStudent {
	public static void main()
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your marks : ");
		int marks = sc.nextInt();
		
		String grade = blc.Student.calculateGrade(marks);
		
		char ch = grade.charAt(0);
		if(ch == 'F')
		{
			System.err.println("You are fail, your marks is < 40");
			System.exit(0);
		}
		
		System.out.println("Your Marks is: "+marks+" and your Grade is = "+grade);
	}
}

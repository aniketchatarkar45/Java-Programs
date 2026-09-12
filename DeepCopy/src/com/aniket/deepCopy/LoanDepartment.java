package com.aniket.deepCopy;

public class LoanDepartment 
{
	public static void checkEligibility(Employee emp)
	{
		if(emp.getCivilScore() > 760)
		{
			IO.println("Eligible for Personal Loan");
		}
		else if(emp.getCivilScore() > 650)
		{
			IO.println("Eligible for Home Loan");
		}
		else if(emp.getCivilScore() > 600)
		{
			IO.println("Eligible for Gold Loan");
		}
		else
		{
			System.err.println("Need Improvement");
		}
	}
}

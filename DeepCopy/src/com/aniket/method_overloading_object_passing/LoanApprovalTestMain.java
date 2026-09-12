package com.aniket.method_overloading_object_passing;

public class LoanApprovalTestMain 
{

	public static void main(String[] args) 
	{
		String name = IO.readln("Enter Name : ");
		int creditScore = Integer.parseInt(IO.readln("Enter credit score : "));
		
		Applicant applicant = new Applicant(name, creditScore);
		
		LoanApproval loan = LoanApprovalCalculator.calculateLoanStatus(applicant);
		
		IO.println(loan);
	}
}

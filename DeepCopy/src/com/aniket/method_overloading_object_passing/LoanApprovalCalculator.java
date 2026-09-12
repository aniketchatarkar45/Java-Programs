package com.aniket.method_overloading_object_passing;

public class LoanApprovalCalculator 
{
	public static LoanApproval calculateLoanStatus(Applicant app)
	{
		double credScore = app.getCreditScore();
		LoanApproval loanApproval = null;
		
		if(credScore >= 800)
		{
			loanApproval = new LoanApproval(app, "Approval");
		}
		else if(credScore >= 700)
		{
			loanApproval = new LoanApproval(app, "Under Review");
		}
		else
		{
			loanApproval = new LoanApproval(app, "Rejected");
		}
		
		return loanApproval;
	}
}

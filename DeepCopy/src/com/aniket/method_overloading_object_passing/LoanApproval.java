package com.aniket.method_overloading_object_passing;

public class LoanApproval 
{
	private Applicant applicant;
	private String loanStatus;
	
	public LoanApproval(Applicant applicant, String loanStatus) 
	{
		this.applicant = applicant;
		this.loanStatus = loanStatus;
	}

	public Applicant getApplicant() {
		return applicant;
	}

	public void setApplicant(Applicant applicant) {
		this.applicant = applicant;
	}

	public String getLoanStatus() {
		return loanStatus;
	}

	public void setLoanStatus(String loanStatus) {
		this.loanStatus = loanStatus;
	}

	public String toString() {
		return "The Applicant "+applicant.getApplicantName()+" is"+this.getLoanStatus();
	}
	
	
	
}

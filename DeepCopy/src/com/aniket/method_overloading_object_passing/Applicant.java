package com.aniket.method_overloading_object_passing;

public class Applicant 
{
	private String applicantName;
	private int creditScore;
	
	public Applicant(String applicantName, int creditScore) 
	{
		this.applicantName = applicantName;
		this.creditScore = creditScore;
	}

	public String getApplicantName() {
		return applicantName;
	}

	public void setApplicantName(String applicantName) {
		this.applicantName = applicantName;
	}

	public int getCreditScore() {
		return creditScore;
	}

	public void setCreditScore(int creditScore) {
		this.creditScore = creditScore;
	}


	public String toString() {
		return "Applicant [applicantName=" + applicantName + "]";
	}	
}

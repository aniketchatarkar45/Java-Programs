package com.aniket.aggregation;

public class Company 
{
	private String companyName;
	private int companyId;
	private String address;
	
	private Employee employee;
	
	public Company(String companyName, int companyId, String address, Employee emp)
	{
		super();
		this.companyName = companyName;
		this.companyId = companyId;
		this.address = address;
		this.employee = emp;
	}

	@Override
	public String toString() {
		return "Company [companyName=" + companyName + ", companyId=" + companyId + ", address=" + address
				+ ", employee=" + employee + "]";
	}
}

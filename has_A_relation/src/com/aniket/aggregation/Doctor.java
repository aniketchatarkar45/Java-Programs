package com.aniket.aggregation;

public class Doctor 
{
	private String drName;
	private String specialization;
	private int expt;

	public Doctor(String drName, String specialization, int expt) 
	{
		super();
		this.drName = drName;
		this.specialization = specialization;
		this.expt = expt;
	}

	@Override
	public String toString() 
	{
		return "Doctor [drName=" + drName + ", specialization=" + specialization + ", expt=" + expt + "]";
	}
}

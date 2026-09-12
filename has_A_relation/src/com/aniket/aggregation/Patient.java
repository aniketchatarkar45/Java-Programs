package com.aniket.aggregation;

public class Patient 
{
	private int patientAge;
	private String patientGender;
	private String desease;
	
	public Patient(int patientAge, String patientGender, String desease) 
	{
		super();
		this.patientAge = patientAge;
		this.patientGender = patientGender;
		this.desease = desease;
	}

	@Override
	public String toString() 
	{
		return "Patient [patientAge=" + patientAge + ", patientGender=" + patientGender + ", desease=" + desease + "]";
	}
}

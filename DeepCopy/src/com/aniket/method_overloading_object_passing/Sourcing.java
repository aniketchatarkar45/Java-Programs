package com.aniket.method_overloading_object_passing;

public class Sourcing 
{
	private int sourceId;
	private String sourceName;
	private double basicSalary;
	private double hRAPer;
	private double dAPer;
	private int enrollmentTarget;
	private int enrollmentReached;
	private double perkPerEnrollment;
	
	public Sourcing(int sourceId, String sourceName, double basicSalary, double hRAPer, double dAPer,
			int enrollmentTarget, int enrollmentReached, double perkPerEnrollment) 
	{
		this.sourceId = sourceId;
		this.sourceName = sourceName;
		this.basicSalary = basicSalary;
		this.hRAPer = hRAPer;
		this.dAPer = dAPer;
		this.enrollmentTarget = enrollmentTarget;
		this.enrollmentReached = enrollmentReached;
		this.perkPerEnrollment = perkPerEnrollment;
	}
	
	public double calculateGrossSalary()
	{
		return (basicSalary + hRAPer + dAPer + (((enrollmentReached / enrollmentTarget) * 100) * perkPerEnrollment));
	}	
}

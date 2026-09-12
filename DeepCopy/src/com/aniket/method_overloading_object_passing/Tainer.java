package com.aniket.method_overloading_object_passing;

public class Tainer 
{
	private int tainerId;
	private String tainerName;
	private double basicSalary;
	private double hRAPer;
	private double dAPer;
	private int batchCount;
	private double perkPerBatch;
	
	public Tainer(int tainerId, String tainerName, double basicSalary, double hRAPer, double dAPer, int batchCount,
			double perkPerBatch) 
	{
		this.tainerId = tainerId;
		this.tainerName = tainerName;
		this.basicSalary = basicSalary;
		this.hRAPer = hRAPer;
		this.dAPer = dAPer;
		this.batchCount = batchCount;
		this.perkPerBatch = perkPerBatch;
	}
	
	
	public double calculateGrossSalary()
	{
		return (basicSalary + hRAPer + dAPer + (batchCount * perkPerBatch));
	}	
}

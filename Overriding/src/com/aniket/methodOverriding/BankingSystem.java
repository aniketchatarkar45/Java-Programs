package com.aniket.methodOverriding;

public class BankingSystem 
{
	public static void main(String[] args) 
	{
		// Up Casting
		Bank bank = new SBI("RBIHYD00001", "SBIHYD00045");
		
		// Variable-hiding
		System.out.println("IFSC Code : "+bank.ifsc);
		
		// Method Overriding
		bank.loan();
		
		// Static Method Hiding
        Bank.rules();
        
        // Co-variant Return Type
        System.out.println("Returned Object : "
                + bank.getBank().getClass().getSimpleName());

	}
}

class Bank
{
	protected String ifsc;
	
	public Bank(String ifsc)
	{
		this.ifsc = ifsc;
	}
	
	public void loan()
	{
		System.out.println("Bank provides loan.");
	}
	
	public static void rules()
	{
		System.out.println("Follow RBI Guidelines.");
	}
	
	public Bank getBank()
	{
		return this;
	}
}


class SBI extends Bank
{
	protected String ifsc;
	
	public SBI(String ifsc, String sbiIfsc)
	{
		super(ifsc);
		this.ifsc = sbiIfsc;
	}
	
	@Override
	public void loan()
	{
		System.out.println("SBI provides loan at 9.2% ROI.");
	}
	
	public static void rules()
	{
		System.out.println("SBI follows its internal policies.");
	}
	
	@Override
	public SBI getBank()
	{
		return this;
	}
	
}


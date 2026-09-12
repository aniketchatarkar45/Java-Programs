package com.aniket.deepCopy;

public class Main 
{
	public static void main(String []args)
	{
		String name = IO.readln("Enter emp Name : ");
		int id = Integer.parseInt(IO.readln("Enter emp Id : "));
		double balance = Double.parseDouble(IO.readln("Enter balance : "));
		double civil = Double.parseDouble(IO.readln("Enter civil score : "));
		long mobile = Long.parseLong(IO.readln("Enter mobile number : "));
		String address = IO.readln("Enter emp Address : ");
		
		Employee emp = new Employee(name, id, balance, civil, mobile, address);
		
		LoanDepartment.checkEligibility(emp);
		IO.print(emp);
	}
}



package com.aniket.aggregation;

public class Main_cmp_emp 
{
	public static void main(String []args)
	{
//		Employee emp = new Employee("Ravi", 101, 120000.00);
		
		Employee emp1 = new Employee("RaviShankar", 102, 120000.00);
		
		Company cmp = new Company("NareshIt", 101, "Ameerpet Hyderabad", emp1);
		
		IO.println(cmp);
	}
}

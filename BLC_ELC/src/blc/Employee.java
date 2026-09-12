package blc;

public class Employee {
	public static double CalculateNetSalary(double basicSalary)
	{
		double hra = (basicSalary * 20) / 100;
		
		double da = (basicSalary * 10) / 100;
		
		double netSalary = basicSalary + hra + da;
		
		return netSalary;
	}
}

package elc;

public class MainForEmployee {
	public static void main()
	{
		double salary = Double.parseDouble(IO.readln("Enter your salary : "));
		
		if(salary <= 0)
		{
			System.err.println("Salary must be > 0");
			System.exit(0);
		}
		
		double totSalary = blc.Employee.CalculateNetSalary(salary);
		
		IO.println("Salary : "+totSalary);
	}
}

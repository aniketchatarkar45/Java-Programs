package static_factory;

public class EmployeeDemp 
{
	public static void main(String []args)
	{
		while(true)
		{
			String name = IO.readln("Enter Employee Name : ");
			int id = Integer.parseInt(IO.readln("Enter Employee Id : "));
			double salary = Double.parseDouble(IO.readln("Enter Employee Salary : "));
			String department = IO.readln("Enter Employee Department : ");
			
			Employeee emp = Employeee.createEmployeeObject(name, id, department, salary);
			
			IO.println(emp);
			
			String choice = IO.readln("you want Continue to create and return more Employee object : ");
			
			if(choice.equalsIgnoreCase("No"))
			{
				System.err.println("Okay, Thanks for your confirmation..!!");
				System.exit(0);
			}
		}
	}
}

class Employeee
{
	private String name;
	private int id;
	private String department;
	private double salary;
	
	private Employeee(String name, int id, String department, double salary) 
	{
		if(name == null || name.isBlank() || name.equals(""))
		{
			System.err.println("Invalid Name..!!");
			System.exit(0);
		}
		
		if(id < 0)
		{
			System.err.println("Invalid Id..!!");
			System.exit(0);
		}
		
		if(department == null || department.isBlank() || department.equals(""))
		{
			System.err.println("Invalid Department..!!");
			System.exit(0);
		}
		
		if(salary < 0)
		{
			System.err.println("Invalid Salary..!!");
			System.exit(0);
		}

		
		this.name = name;
		this.id = id;
		this.department = department;
		this.salary = salary;
	}
	
	public static Employeee createEmployeeObject(String name, int id, String department, double salary)
	{
		Employeee emp = new Employeee(name, id, department, salary);
		return emp;
	}
	
	public double calculateAnnualSalary()
	{
		double annualSalary = this.salary * 12;
		
		double bonus = switch(department.toLowerCase())
		{
			case "sales" -> annualSalary * 0.08;
			
			case "engineering" -> annualSalary * 0.10;
			
			case "hr" -> annualSalary * 0.15;
			
			default -> annualSalary * 0.05;
		};
		
		return annualSalary + bonus;
	}

	public String toString() 
	{
		return "Employee [Name = " + name + ", Id = " + id + ", Department = " + department + ", Salary = " + salary + " Annual Salary = "+calculateAnnualSalary()+"]";
	}	
}


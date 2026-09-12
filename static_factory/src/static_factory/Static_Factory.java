package static_factory;

public class Static_Factory 
{
	public static void main(String []args)
	{
		int noOfEmployee = Integer.parseInt(IO.readln("Enter number of Employee : "));
		
		//used for loop, for Reusability
		for(int i=1; i<=noOfEmployee; i++)
		{	
			String name = IO.readln("Enter Employee Name : ");
			int age = Integer.parseInt(IO.readln("Enter Employee Age : "));
			int yearOfExperience = Integer.parseInt(IO.readln("Enter Employee Experience : "));
			double salary = Double.parseDouble(IO.readln("Enter Employee Salary : "));			
			
			Employee emp1 = Employee.getEmployeeObject(name, age, yearOfExperience, salary);
			IO.println(emp1);
			
			int noOfProject = Integer.parseInt(IO.readln("Enter Number of Project : "));
			emp1.incrementSalary(noOfProject);
			IO.println("Updated Salary : "+emp1.getSalary());
		}
	}
}

class Employee 
{
	//Data Hiding
	private String name;
	private int age;
	private int yearOfExperience;
	private double salary;
		
	private Employee(String name, int age, int yearOfExperience, double salary) 
	{
		//validations
		if(yearOfExperience < 0)
		{
			System.err.println("Invalid Experience..!");
			System.exit(0);
		} 
		
		if(salary < 0)
		{
			System.err.println("Invalid Salary..!");
			System.exit(0);
		} 
		
		
		//Variable Shadowing
		this.name = name;
		this.age = age;
		this.yearOfExperience = yearOfExperience;
		this.salary = salary;
	}
	
	
	//Static Factory Method
	public static Employee getEmployeeObject(String name, int age, int yearOfExperience, double salary)
	{
		Employee emp = new Employee(name, age, yearOfExperience, salary);
		return emp;
	}
	
	
	public void incrementSalary(double noOfProject)
	{
		if(noOfProject >= 10)
		{
			salary = salary + 10000;
		}
		else if(noOfProject >= 5)
		{
			salary = salary + 5000;
		}
	}
		
	//Getter
	public double getSalary() 
	{
		return salary;
	}

	//Setter
	public void setSalary(double salary) 
	{
		this.salary = salary;
	}

	//using toString()
	public String toString() 
	{
		return "Employee [name=" + name + ", age=" + age + ", yearOfExperience=" + yearOfExperience
				+ ", salary=" + salary + "]";
	}		
}

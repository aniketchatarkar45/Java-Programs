package a_com.Vector_class;

import java.util.Vector;

//Suitable for perform add/remove operation on Single Object
//Note : break is compulsory but it is only suitable if we want to delete only one object, If we want to delete/add multiple objects then this scenario is not suitable.

record Employee(Integer id, String name, Double salary)
{
	
}

public class FailFastIteratorOccur {

	public static void main(String[] args) 
	{
		Vector<Employee> listOfEmployees = new Vector<>();
		listOfEmployees.add(new Employee(101, "Scott", 78890.90));
		listOfEmployees.add(new Employee(102, "Smith", 98890.90));
		listOfEmployees.add(new Employee(103, "John", 65890.90));
		listOfEmployees.add(new Employee(104, "Alen", 91890.90));
		listOfEmployees.add(new Employee(105, "Sanju", 99890.90));

		IO.println("Original Object");
		for(Employee employee : listOfEmployees)
		{
			IO.println(employee);
		}

	
		Integer id = Integer.valueOf(IO.readln("Enter the employee id to delete :"));

		for(Employee employee : listOfEmployees)
		{
			if(employee.id().equals(id))
			{
				listOfEmployees.remove(employee); //this remove() method belong to Vector class
				break; //break is compulsory otherwise java.util.ConcurrentModificationException
			}
		}

		IO.println("Employee Object after deleting based on the id ");
		for(Employee employee : listOfEmployees)
		{
			IO.println(employee);
		}
	}
}

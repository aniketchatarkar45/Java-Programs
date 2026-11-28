package a_com.HashMap_class;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class StudentDataManagement {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		HashMap<String, Integer> studentData = new HashMap<>();
		
		IO.println("------ Student Management Menu ------");
		IO.println("1. Add Student");
		IO.println("2. Update Marks");
		IO.println("3. Delete Student");
		IO.println("4. Search Student");
		IO.println("5. Display All Students");
		IO.println("6. Show Topper");
		IO.println("7. Show Lowest Scorer");
		IO.println("8. Show Total and Average Marks");
		IO.println("9. Exit");
		
		while(true) 
		{
			
			
			IO.println("Enter your choice : ");
			int choice = Integer.parseInt(sc.nextLine());
			
			switch(choice)
			{
				case 1 ->
				{
					IO.println("Enter Student Name : ");
					String name = sc.nextLine();
					
					IO.println("Enter Student Marks : ");
					Integer marks = Integer.valueOf(sc.nextLine());
					
					studentData.put(name, marks);
					
					IO.println("Student added successfully!");
				}
				case 2 ->
				{
					IO.println("Enter student name to update : ");
					String name = sc.nextLine();
					
					IO.println("Enter Incremental Marks : ");
					Integer marks = Integer.valueOf(sc.nextLine());
					
					studentData.computeIfPresent(name, (k, v) -> v + marks);
					IO.println("Marks updated.");
				}
				case 3 ->
				{
					IO.println("Enter student name to Delete : ");
					String name = sc.nextLine();
					
					if(studentData.containsKey(name)) {
						studentData.remove(name);
						IO.println("Student "+name+" is deleted successfully!!!");
					}
					else {
						IO.println("Student "+name+" is Not available.");
					}
				}
				case 4 ->
				{
					IO.println("Enter student name to Search : ");
					String name = sc.nextLine();
					
					if(studentData.containsKey(name)) {
						IO.println("Student is Found :");
						IO.println(studentData.keySet()+" : "+studentData.values());
					}
					else {
						IO.println("Student "+name+" is NOT Available.");
					}
				}
				case 5 ->
				{
					IO.println("All Student Data : ");
					studentData.forEach((k, v) -> IO.println(k+" : "+v));
				}
				case 6 ->
				{
					Integer max = Collections.max(studentData.values());
					
					for(Map.Entry<String, Integer> entry : studentData.entrySet())
					{
						if(entry.getValue().equals(max))
						{
							IO.println("Topper: "+entry.getKey()+" : "+entry.getValue());
						}
					}
				}
				case 7 ->
				{
					Integer min = Collections.min(studentData.values());
					
					for(Map.Entry<String, Integer> entry : studentData.entrySet())
					{
						if(entry.getValue().equals(min))
						{
							IO.println("Lowest Scorer : "+entry.getKey()+" : "+entry.getValue());
						}
					}
				}
				case 8 ->
				{
					int total = 0;
					
					for(String str : studentData.keySet())
					{
						total = total + studentData.get(str);
					}
					
					IO.println("Total Marks : "+total);
					IO.println("Average Marks: "+(total / studentData.size()));
				}
				case 9 ->
				{
					System.exit(0);
					IO.println("Thank You!!");
				}
				default -> System.err.println("Invalid Choice!");
			}
		}
	}
}

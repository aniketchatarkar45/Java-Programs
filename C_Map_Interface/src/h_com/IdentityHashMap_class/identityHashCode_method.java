package h_com.IdentityHashMap_class;

import java.util.Objects;

class Student
{
	private int roll;
	
	public Student(int roll)
	{
		this.roll = roll;
	}
	
	@Override
	public int hashCode() 
	{
		return this.roll;
	}

	@Override
	public boolean equals(Object obj) 
	{
		if(obj instanceof Student student)
		{
			if(this.roll == student.roll)
			{
				return true;
			}
			else {
				return false;
			}
		}
		else {
			IO.println("Object comparison is NOT possible!");
			return false;
		}
	}
}

public class identityHashCode_method {

	public static void main(String[] args) 
	{
		Student s1 = new Student(111);
		
		IO.println(s1.hashCode());
		
		IO.println(System.identityHashCode(s1));
	}
}

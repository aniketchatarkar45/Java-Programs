package a_com.Vector_class;

import java.util.Vector;

//add all the elements of Vector

public class VectorDemo1 
{
	public static void main(String[] args) 
	{
		Vector<Integer> listOfNumbers = new Vector<>();
		listOfNumbers.add(100);
		listOfNumbers.add(200);
		listOfNumbers.add(300);
		listOfNumbers.add(400);
		listOfNumbers.add(500);

		Integer sum = 0;

		for(Integer num : listOfNumbers)
		{
			sum = sum + num;
		}
		
		IO.println("Sum of all the elements :"+sum);
	}
}

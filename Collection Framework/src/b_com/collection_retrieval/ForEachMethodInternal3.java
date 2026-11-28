package b_com.collection_retrieval;

import java.util.Vector;

public class ForEachMethodInternal3 {

	public static void main(String[] args) 
	{
		Vector<String> listOfCity = new Vector<>();
		
		listOfCity.add("Hyderabad");
		listOfCity.add("Kolkata");
		listOfCity.add("Pune");
		listOfCity.add("Indore");
		listOfCity.add("Mumbai");

		//Directly passing Lambda
		listOfCity.forEach(city -> IO.println(city));

	}

}

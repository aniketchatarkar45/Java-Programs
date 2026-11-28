package c_com.MixingGenericWithNonGeneric;

import java.util.ArrayList;

class Car
{
	
}

public class AssigningGenericToRaw {

	public static void main(String[] args) 
	{
		ArrayList<Car> a = new ArrayList<>();
		
		a.add(new Car());
		a.add(new Car());
		a.add(new Car());

		ArrayList b = a; //assigning Generic to raw type

		IO.println(b);
	}
}

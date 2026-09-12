package com.aniket.oops;

public class MainForDogD {
	
	
	void main()
	{
		DogDetails d1 = new DogDetails();
		d1.name = "Doggy Don";
		d1.color = "Black & White";
		d1.age = 10;
		d1.height = 2.9;
		d1.weight = 20;
		d1.breed = "Husky";
		
		d1.run();
		d1.bark();
		d1.bite();
		d1.sleep();
		d1.personalInfo();
		
		IO.println("-------------------------------------------------------------------------------");
		
		DogDetails d2 = new DogDetails();
		d2.name = "Mini-Tiger";
		d2.color = "Green";
		d2.age = 12;
		d2.height = 2.9;
		d2.weight = 20;
		d2.breed = "Liabra";
		
		d2.run();
		d2.bark();
		d2.bite();
		d2.sleep();
		d2.personalInfo();
		
		IO.println("-------------------------------------------------------------------------------");
		
		if(d1.age > d2.age)
		{
			IO.println(d1.name+" is Elder than "+d2.name);
		}
		else
		{
			IO.println(d2.name+" is Elder than "+d1.name);
		}
		
		
	}
}

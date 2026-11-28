package a_com.Vector_class;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

record Trainer(Integer id, String name)
{
	
}

public class asIterator 
{
	public static void main(String[] args) 
	{
		Trainer t1 = new Trainer(111, "Scott");
		Trainer t2 = new Trainer(222, "Miller");
		Trainer t3 = new Trainer(333, "Alen");
		Trainer t4 = new Trainer(444, "Bob");
		
		Vector<Trainer> listOfTrainers = new Vector<>();
		
		listOfTrainers.add(t1);
		listOfTrainers.add(t2);
		listOfTrainers.add(t3);
		listOfTrainers.add(t4);		
		
//		Comparator<Trainer> cmp = (c1, c2) -> Integer.compare(c2.id(), c1.id()); //based on the ID
//		Comparator<Trainer> cmp1 = (tr1, tr2) -> tr1.name().compareTo(tr2.name()); //based on the Name
		
		listOfTrainers.sort((p1, p2) -> p1.name().compareTo(p2.name())); //Directly passing Comparator Lambda
		IO.println("Trainer Object sorted based on the Name : ");
		
		//how to convert a Vector's Enumeration into an Iterator and then process the elements using forEachRemaining().
		Enumeration elements = listOfTrainers.elements();
		Iterator asItr = elements.asIterator();
		asItr.forEachRemaining(trainer -> IO.println(trainer));
	}
}

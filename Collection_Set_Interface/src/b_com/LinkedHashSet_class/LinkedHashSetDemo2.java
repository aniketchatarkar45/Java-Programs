package b_com.LinkedHashSet_class;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo2 {

	public static void main(String[] args) 
	{
		LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<>();
		
		linkedHashSet.add(10);
		linkedHashSet.add(5);
		linkedHashSet.add(15);
		linkedHashSet.add(20);
		linkedHashSet.add(5);
		
		IO.println("LinkedHashSet Element : "+linkedHashSet);
		
		int elementToCheck = 15;
		
		if(linkedHashSet.contains(elementToCheck)) {
			IO.println(elementToCheck+" is present in the Linked Hash Set");
		}
		else {			
			IO.println(elementToCheck+" is  NOT present in the Linked Hash Set");
		}
		
		int elementToRemove = 10;
		linkedHashSet.remove(elementToRemove);
		IO.println("After removing "+elementToRemove+", LinkedHashSet elements : "+linkedHashSet);
	
		linkedHashSet.clear();
		IO.println("After clearing, LinkedHashSet elements : "+linkedHashSet); //[]
	}
}

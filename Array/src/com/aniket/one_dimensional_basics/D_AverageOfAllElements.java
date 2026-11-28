package com.aniket.one_dimensional_basics;

public class D_AverageOfAllElements {

	//WAP  to calculate the student marks and find out the total average.
	public static void main(String[] args) {
		int noOfSubjects = Integer.parseInt(IO.readln("Enter total number of subjects: "));
		
		int[] marks = new int[noOfSubjects];
		
		for(int i=0; i<marks.length; i++) {
			IO.print("Enter "+(i+1)+" Subject marks: ");
			marks[i] = Integer.parseInt(IO.readln());
		}
		
		//Finding the total marks
		double total = 0.0;
		
		for(int mark : marks)
		{
			total = total + mark;
		}
		
		IO.println("Total marks is: "+total);
		IO.println("Average is: "+(total/noOfSubjects));
	}

}

package com.aniket.aggregation;

public class Main_clg_std 
{
	public static void main(String[] args) 
	{
		Student std1 = new Student(21, "Aniket", "BCA");
		
		Collage clg = new Collage("Deogiri", 3, "Sambhajinagar", std1);
		clg.displayClgDetails();
	}
}

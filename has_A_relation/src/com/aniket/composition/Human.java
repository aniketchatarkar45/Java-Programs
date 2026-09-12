package com.aniket.composition;

import java.util.*;

public class Human 
{
	private String gender;
	private int age;
	private String name;
	private Heart heart;
	
	public Human(String gender, int age, String name)
	{
		this.gender = gender;
		this.age = age;
		this.name = name;
		
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Heart Rate: ");
		int rate = sc.nextInt();
		
		System.out.print("Enter Blood Pressure Level: ");
		int bloodPressure = sc.nextInt();
		
		System.out.print("Enter Spo2: ");
		int spo2 = sc.nextInt();
		sc.nextLine();
		
		System.out.print("Enter Heart Rhythm: ");
		String rhythm = sc.nextLine();
		
		heart = new Heart(rate, bloodPressure, spo2, rhythm);     //Composition
		
		sc.close();
	}
	
	public void displayHumanDetails()
	{
		IO.println("Your Name is : "+this.name);
		IO.println("Your Age is : "+this.age);
		IO.println("Your Gender is : "+this.gender);
		
		heart.heartDisplayDetails();
	}
}

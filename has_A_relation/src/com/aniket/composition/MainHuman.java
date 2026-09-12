package com.aniket.composition;

import java.util.*;

public class MainHuman 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter you Name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter you Age: ");
		int age = sc.nextInt();	
		sc.nextLine();
		
		System.out.print("Enter your Gender: ");
		String gender = sc.nextLine();
		
		Human human = new Human(gender, age, name);
		
		human.displayHumanDetails();
		
		sc.close();
	}
}

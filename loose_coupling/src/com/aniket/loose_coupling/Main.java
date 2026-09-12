package com.aniket.loose_coupling;

public class Main {

	public static void main(String[] args) 
	{
		SimFactory.creatingSim(new Jio(), new BSNL(), new Airtel());
	}
}

package com.aniket.aggregation;

public class Main_Hospital 
{
	public static void main(String[] args) 
	{
		Patient patient = new Patient(29, "Male", "Fever");
		
		Doctor doctor = new Doctor("Kisna", "Homogenius", 10);
		
		Hospital hospital = new Hospital("Deogiri", "Chh. Sambhajinagar", 9876543210L, patient, doctor);
		IO.print(hospital);
	}
}

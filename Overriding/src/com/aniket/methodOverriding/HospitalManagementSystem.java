package com.aniket.methodOverriding;

public class HospitalManagementSystem {

	public static void main(String[] args) 
	{
		Doctor dr = new Cardiologist(101, "Aniket", "Heart Specialist");  //Up-casting
	
		dr.treatPatient();	
		
//		Cardiologist cardio = (Cardiologist) dr;    //Down-casting
//		
//		cardio.performECG();
		
		if(dr instanceof Cardiologist)
		{
			Cardiologist cardio = (Cardiologist) dr;    //Down-casting
			
			cardio.performECG();
		}
	}

}


class Doctor
{
	int doctorId;
	String doctorName;
	
	public Doctor(int doctorId, String doctorName)
	{
		this.doctorId = doctorId;
		this.doctorName = doctorName;		
	}
	
	public void treatPatient()
	{
		System.out.println("Doctor Id : " + doctorId);
        System.out.println("Doctor Name : " + doctorName);
		System.out.println("Doctor is treating the patient.");
	}
}

class Cardiologist extends Doctor
{
	String specialization;
	
	public Cardiologist(int doctorId, String doctorName, String specialization)
	{
		super(doctorId, doctorName);
		this.specialization = specialization;
	}
	
	@Override
	public void treatPatient()
	{
		System.out.println("Doctor Id : " + doctorId);
        System.out.println("Doctor Name : " + doctorName);
        System.out.println("Specialization : " + specialization);
        System.out.println("\nCardiologist is treating heart patients.");
	}
	
	public void performECG()
	{
		System.out.println("ECG Completed Successfully.");
	}
}

























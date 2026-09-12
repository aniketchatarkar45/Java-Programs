package com.aniket.aggregation;

public class Hospital 
{
	private String hospitalName;
	private String location;
	private long contactNumber;
	
	private Patient patient;
	private Doctor doctor;
	
	public Hospital(String hospitalName, String location, long contactNumber, Patient patient, Doctor doctor) 
	{
		super();
		this.hospitalName = hospitalName;
		this.location = location;
		this.contactNumber = contactNumber;
		
		this.patient = patient;
		this.doctor = doctor;
	}

	@Override
	public String toString() 
	{
		return "Hospital [hospitalName=" + hospitalName + ", location=" + location + ", contactNumber=" + contactNumber
				+ ", patient=" + patient + ", doctor=" + doctor + "]";
	}
}

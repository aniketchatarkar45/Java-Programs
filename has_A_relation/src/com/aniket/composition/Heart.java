package com.aniket.composition;

public class Heart 
{
	private int heartRate;         
	private int bloodPressure;   
	private int spo2;               
	private String heartRhythm;     
	
	public Heart(int heartRate, int bloodPressure, int spo2, String heartRhythm) {
		super();
		this.heartRate = heartRate;
		this.bloodPressure = bloodPressure;
		this.spo2 = spo2;
		this.heartRhythm = heartRhythm;
	}

	public String calculateHeartRate()
	{
		String heartRateStatus = "null";
		
		if(heartRate > 100)
		{
			heartRateStatus = "Critical";
		}
		else if(heartRate > 80)
		{
			heartRateStatus = "Average";
		}
		else if(heartRate > 60)
		{
			heartRateStatus = "Very Good";
		}
		else 
		{
			heartRateStatus = "Excellent";
		}
		
		return heartRateStatus;
	}
	
	public String calculateBloodPressure()
	{
		String bloodPressureStatus = "Normal";
		
		if(bloodPressure > 160)
		{
			bloodPressureStatus = "Critical";
		}
		else if(bloodPressure > 140)
		{
			bloodPressureStatus = "Poor";
		}
		else if(bloodPressure > 120)
		{
			bloodPressureStatus = "Average";
		}
		else if(bloodPressure > 110)
		{
			bloodPressureStatus = "Good";
		}
		else
		{
			bloodPressureStatus = "Excellent";
		}
		
		return bloodPressureStatus;
	}
	
	public String calculate_spo2()
	{
		String spo2Status = "Normal";
		
		if(spo2 >= 98 && spo2 <= 100)
		{
			spo2Status = "Excellent";
		}
		else if(spo2 >= 95 && spo2 <= 97)
		{
			spo2Status = "Good";
		}
		else if(spo2 >= 90 && spo2 <= 94)
		{
			spo2Status = "Low";
		}
		else
		{
			spo2Status = "Critical";
		}
		
		return spo2Status;
	}
	
	public String calculateHeartRhythm()
	{
		String heartRhythmStatus = "Normal";
		
		if(heartRhythm.equalsIgnoreCase("Normal"))
		{
			heartRhythmStatus = "Normal Sinus Rhythm";
		}
		else if(heartRhythm.equalsIgnoreCase("Irregular"))
		{
			heartRhythmStatus = "Abnormal Rhythm";
		}
		return heartRhythmStatus;
	}
	
	public void heartDisplayDetails()
	{
		IO.println("Your Heart Rate is : "+this.heartRate+", which is "+this.calculateHeartRate());
		IO.println("Your Blood Pressure is : "+this.bloodPressure+", which is "+this.calculateBloodPressure());
		IO.println("Your Blood Oxigen Level is : "+this.spo2+", which is "+this.calculate_spo2());
		IO.println("Your Heart Rhythm is : "+this.heartRhythm+", which is "+this.calculateHeartRhythm());
	}
}

package h_com.synchronization;

class VaccineEligibility
{
	private int age;
	private boolean hasHealthCondition;
	
	public VaccineEligibility(int age, boolean hasHealthCondition) 
	{
		super();
		this.age = age;
		this.hasHealthCondition = hasHealthCondition;
	}
	
	public boolean isEligible()
	{
		return(age >= 18 && (age < 60 || hasHealthCondition));	
	}
}

class DoseBooking				
{
	private boolean booked;
	
	
	public void bookDose()
	{		
		if(booked)
		{
			throw new RuntimeException("Dose already booked.");
		}
		
		booked = true;
	}
	
	public boolean isDoseBooked()
	{
		return booked;
	}
}

class User
{
	private String name;
	private VaccineEligibility eligibility;
	private DoseBooking doseBooking;

	public User(String name, int age, boolean hasHealthCondition) 
	{
		super();
		this.name = name;
		
		this.eligibility = new VaccineEligibility(age, hasHealthCondition);
		this.doseBooking = new DoseBooking();
	}
	
	public boolean checkEligible()
	{
		return eligibility.isEligible();
	}
	
	public void bookDose()
	{
		if(!checkEligible())
		{
			throw new RuntimeException(name+" is not eligible for the vaccine.");
		}
		
		doseBooking.bookDose();
		IO.println("Dose booked successfully for "+this.name);
	}
	
	public boolean isDoseBooked()
	{
		return doseBooking.isDoseBooked();
	}
}


public class CoronaVaccineApp 
{
	public static void main(String[] args) 
	{
		User	 user1 = new User("Ramesh", 25, false);
		User user2 = new User("Ravi", 65, false);
		
		Thread t1 = new Thread(new Runnable()
		{
			@Override
			public void run() 
			{
				try
				{
					user1.bookDose();
				}
				catch(RuntimeException e)
				{
					IO.println(e.getMessage());
				}
			}
		});
		
		Thread t2 = new Thread(new Runnable()
		{

			@Override
			public void run() 
			{
				try
				{
					user2.bookDose();
				}
				catch(RuntimeException e)
				{
					IO.println(e.getMessage());
				}
			}
		});
		
		t1.start();
		t2.start();
	}
}

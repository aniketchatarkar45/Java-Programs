package com.aniket.composition;

public class Principal 
{
	private String name;
	private String loyeeId;
	private int experience;
	private String qualification;
	
	public Principal(String name, String loyeeId, int experience, String qualification) 
	{
		super();
		this.name = name;
		this.loyeeId = loyeeId;
		this.experience = experience;
		this.qualification = qualification;
	}

	@Override
	public String toString() 
	{
		return "Principal [name=" + name + ", loyeeId=" + loyeeId + ", experience=" + experience + ", qualification="
				+ qualification + "]";
	}	
}

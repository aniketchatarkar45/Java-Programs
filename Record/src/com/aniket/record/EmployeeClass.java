package com.aniket.record;

import java.util.Objects;

public class EmployeeClass 
{
	private int id;
	private String name;
	
	//Parameterized Constructor
	public EmployeeClass(int id, String name) 
	{
		super();
		this.id = id;
		this.name = name;
	}

	//Setters & Getters
	public int getId() 
	{
		return id;
	}
	public void setId(int id)
	{
		this.id = id;
	}
	public String getName() 
	{
		return name;
	}
	public void setName(String name)
	{
		this.name = name;
	}

	@Override
	public int hashCode() 
	{
		return Objects.hash(Integer.valueOf(id), name);
	}

	@Override
	public boolean equals(Object obj) 
	{
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		EmployeeClass other = (EmployeeClass) obj;
		return id == other.id && Objects.equals(name, other.name);
	}

	@Override
	public String toString() 
	{
		return "EmployeeClass [id=" + id + ", name=" + name + "]";
	}
}

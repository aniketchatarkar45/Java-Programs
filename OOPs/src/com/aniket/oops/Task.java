package com.aniket.oops;

public class Task 
{
	private String title;
	private String description;
	private String priority;
	private boolean completed;
	
	public void setTask(String title, String description, String priority)
	{
		this.title = title;
		this.description = description;
		this.priority = priority;
		this.completed = false;
		
	}
	
	public void updateDescription(String newDescription)
	{
		description = newDescription;
	}
	public void updatePriority(String newPriority)
	{
		priority = newPriority;
	}
	public void markAsCompleted()
	{
		completed = true;
	}
	
	
	public String getTitle()
	{
		return title;
	}
	
	public String getDescription()
	{
		return description;
	}
	
	public String getPriority()
	{
		return priority;
	}
	
	public boolean isCompleted()
	{
		return completed;
	}	
}

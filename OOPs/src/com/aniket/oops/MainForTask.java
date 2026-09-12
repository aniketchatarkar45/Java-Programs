package com.aniket.oops;

public class MainForTask 
{

	public void main()
	{
		Task t1 = new Task();
			
		String title = IO.readln("Enter Title : ");
		String desc = IO.readln("Enter Description : ");
		String priority = IO.readln("Enter Priority : ");
		
		if(title == null || title.trim().isEmpty())
        {
            IO.println("Error: Invalid title.");
            return;
        }

        if(desc == null || desc.trim().isEmpty())
        {
            IO.println("Error: Invalid description.");
            return;
        }
		
		t1.setTask(title, desc, priority);
			
		IO.println("Task Title: "+t1.getTitle());
		IO.println("Task Description: "+t1.getDescription());
		IO.println("Task Priority : "+t1.getPriority());
		IO.println("Is Task completed : "+t1.isCompleted());
	}
}


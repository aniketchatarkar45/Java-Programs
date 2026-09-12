package com.aniket.anonymous_inner_class;

class Outer
{
	String name;
		
	public Outer(String name)
	{
		super();
		this.name = name;
	}

	class Inner
	{
		String name;
		int age;
		
		public Inner(String name, int age)
		{
			this.name = name;
			this.age = age;
		}

		@Override
		public String toString()
		{			
			return "Inner [name=" + this.name + ", age=" + age + ", OuterName="+Outer.this.name+"]";
		}		
	}
}

public class OuterVSInner
{
	public static void main(String[] args)
	{
		Outer.Inner in = new Outer("Aniket").new Inner("Patil", 21);
		IO.println(in);
	}
}

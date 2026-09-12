package com.aniket.oops;

public class MainForFanD
{
	void main()
	{
		FanDetails f1 = new FanDetails();
		
		f1.name = IO.readln("Enter fan name : ");
		f1.wings = Integer.parseInt(IO.readln("Enter how many Wings in your Fan : "));
		f1.color = IO.readln("Enter Fan Color : ");
		f1.type = IO.readln("Enter Fan type : ");
		f1.hp = Integer.parseInt(IO.readln("Enter Fan HP : "));
		f1.price = Double.parseDouble(IO.readln("Enter Fan Price : "));
		f1.weight =  Double.parseDouble(IO.readln("Enter Fan Weight : "));
		
		f1.switchOn();
		f1.switchOff();
		f1.description();
	}
}

package com.aniket.factory_design_pattern;

public class FactoryDesignPatternDemo4 
{
	public static void main(String[] args) 
	{
		PrinterDemo demo = new PrinterDemo();
		Printer p = demo.getPrinter();
		p.print();
	}

}

interface Printer 
{
	void print();
}

class PrinterDemo
{
	public Printer getPrinter()
	{
		Printer p = new Printer() 
		{
			@Override
			public void print() {
				IO.println("Printe is working...");
			}
		};
		return p;
	}
}
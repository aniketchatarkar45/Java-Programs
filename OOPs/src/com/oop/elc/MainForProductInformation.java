package com.oop.elc;

import com.oop.blc.ProductInformation;

public class MainForProductInformation 
{
	public static void main(String []args)
	{
		ProductInformation p1 = new ProductInformation();
		
		int id = Integer.parseInt(IO.readln("Enter a Product Id : "));
		String name = IO.readln("Enter Product Name : ");
		double price = Double.parseDouble(IO.readln("Enter Product Price : "));
		
		p1.setProductData(id, name, price);
		p1.getProductData();
	}
}

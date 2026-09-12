package com.oop.blc;

public class ProductInformation 
{
	int productId;
	String productName;
	double productPrice;
	
	public void setProductData(int id, String name, double price)
	{
		productId = id;
		productName = name;
		productPrice = price;
	}
	
	public void getProductData()
	{
		IO.println("Product Id    : "+productId);
		IO.println("Product Name  : "+productName);
		IO.println("Product Price : "+productPrice);
	}
}

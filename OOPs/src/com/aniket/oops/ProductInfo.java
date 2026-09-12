package com.aniket.oops;

import java.util.Scanner;

public class ProductInfo 
{
	String prodName;
	int prodId;
	double prodPrice;
	
	public void setProductData()
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Product Name : ");
		prodName = sc.nextLine();
		
		System.out.print("Enter Product Id : ");
		prodId = sc.nextInt();
		
		System.out.print("Enter Product Price : ");
		prodPrice = sc.nextDouble();
	}
	
	public void getProductData()
	{
		System.out.println("Product Name : "+prodName);
		System.out.println("Product Id : "+prodId);
		System.out.println("Product Price : "+prodPrice);
	}
}



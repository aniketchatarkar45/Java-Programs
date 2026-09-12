package com.aniket.reference_type;

record Product(Integer id, String name)
{
	
}

public class refDemo3 {

	public static void main(String[] args) 
	{
		int size = Integer.parseInt(IO.readln("Enter the number of Products: "));
		
		Product[] products = new Product[size];
		
		//Initializing the product array.
		for(int i=0; i<size; i++) {
			int id = Integer.parseInt(IO.readln("Enter product Id: "));
			String name = IO.readln("Enter product Name: ");
			
			products[i] = new Product(id, name);		
		}
		
		//Printing
		for(Product prod : products) {
			IO.println(prod);
		}
		
		Integer id = Integer.valueOf(IO.readln("Enter the id of the product to search: "));
		
		boolean isFound = false;
		
		for(Product product : products) 
		{
			if(id.equals(product.id())) {
				IO.println("Product Found: "+product);
				isFound = true;
				break;
			}
		}
		
		if(!isFound) {
			IO.println("Sorry product with "+id+" is not available");
		}
		
		
	}
}

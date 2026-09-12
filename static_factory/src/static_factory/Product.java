package static_factory;

public class Product 
{
	private String name;
	private int id;
	private double price;
	
	private Product(String name, int id, double price)
	{
		//Validations
		if(name == null || name.isBlank() || name.equals("null"))
		{
			System.err.println("Invalid Product-Name..!");
			System.exit(0);
		}
		
		if(id < 0 || price < 0)
		{
			System.err.println("Invail Id or Name..!");
			System.exit(0);
		}
		
		this.name = name;
		this.id = id;
		this.price = price;
	}
	
	//Static Factory method.
	public static Product getProductObject(String name, int id, double price)
	{
		Product prod = new Product(name, id, price);
		return prod;
	}


	public String toString() 
	{
		return "Product [name=" + name + ", id=" + id + ", price=" + price + "]";
	}
	
	
	
}
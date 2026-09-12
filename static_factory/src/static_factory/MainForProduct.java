package static_factory;

public class MainForProduct 
{
	public static void main(String []args)
	{
		int numberOfProduct = Integer.parseInt(IO.readln("Enter a Number of Product : "));
		
		for(int i=1; i<=numberOfProduct; i++)
		{
			String name = IO.readln("Enter Product Name : ");
			int id = Integer.parseInt(IO.readln("Enter Product Id : "));
			double price = Double.parseDouble(IO.readln("Enter Product Price : "));
			
			Product p1 =  Product.getProductObject(name, id, price);
			IO.println(p1);
		}
	}
}

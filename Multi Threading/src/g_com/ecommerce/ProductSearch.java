package g_com.ecommerce;

public class ProductSearch extends Thread
{
	String product = "Mobile";
	static int price = 30000;
	String wantedProduct;
	
	public ProductSearch(String wantedProduct)
	{
		this.wantedProduct = wantedProduct;
	}
	
	public static int getPrice()
	{
		return price;
	}
	
	
	public void run() 
	{	
		IO.println("Searching for product...");
		
		try
		{
			Thread.sleep(2000);
			
			if(wantedProduct.equalsIgnoreCase(product))
			{
				IO.println(wantedProduct+" Product found!");
			} 
			else
			{
				throw new InterruptedException("Product is NOT Found");
			}
		}
		catch(InterruptedException e)
		{
			System.err.println(e.getMessage());
		}
	}
}

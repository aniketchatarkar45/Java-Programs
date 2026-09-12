package static_factory;

public class InventoryCart 
{
	private String itemName;
	private double pricePerUnit;
	private int quantityInStock;
	
	double totalValue;
	
	private InventoryCart(String itemName, double pricePerUnit, int quantityInStock) 
	{
		this.itemName = itemName;
		this.pricePerUnit = pricePerUnit;
		this.quantityInStock = quantityInStock;
	}
	
	public static InventoryCart getInventoryObject(String itemName, double pricePerUnit, int quantityInStock)
	{
		InventoryCart inCart = new InventoryCart(itemName, pricePerUnit, quantityInStock);
		return inCart;
	}
	
	public void caluculateTotalValue()
	{
		totalValue = pricePerUnit * quantityInStock;
	}


	public String toString() 
	{
		return "InventoryCart [itemName=" + itemName + ", pricePerUnit=" + pricePerUnit + ", quantityInStock="
				+ quantityInStock + ", TotalValue= "+totalValue+"]";
	}	
}

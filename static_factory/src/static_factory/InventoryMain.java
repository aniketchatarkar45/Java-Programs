package static_factory;

public class InventoryMain 
{

	public static void main(String[] args) 
	{
		String iname = IO.readln("Enter Item Name : ");
		double price = Double.parseDouble(IO.readln("Enter Price per Unit : "));
		int qty = Integer.parseInt(IO.readln("Enter Quantity : "));
		
		InventoryCart invent = InventoryCart.getInventoryObject(iname, price, qty);
		invent.caluculateTotalValue();
		IO.println(invent);
	}

}

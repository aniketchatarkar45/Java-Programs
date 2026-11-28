package com.aniket.factory_design_pattern;

public class FactoryDesignPatternDemo3 {

	public static void main(String[] args)
	{
	    String paymentType = IO.readln("Enter Payment Type [CreditCard / UPI]: ");

	    PaymentGateway factory = new PaymentGateway(); // Creating Factory object

	    Payment p = factory.getPayment(paymentType); // Loose coupling through Payment interface  // similar to ->   Payment p = new CreditCardPayment();   

	    p.processPayment(); // Runtime Polymorphism
	    p.applyDiscount(); // Runtime Polymorphism
	}
}

class PaymentGateway
{
    public Payment getPayment(String paymentType)
    {
        if(paymentType.equalsIgnoreCase("credit card"))
        {
            return new CreditCardPayment(); // Creating CreditCardPayment object
        }
        else if(paymentType.equalsIgnoreCase("UPI"))
        {
            return new UPIPayment(); // Creating UPIPayment object
        }
        else {
            return null;
        }
    }
}

interface Payment
{
	void processPayment();
	void applyDiscount();
}

class CreditCardPayment implements Payment
{
	@Override
	public void processPayment() {
		IO.println("Initiating Credit Card payment");
		IO.println("Processing Credit Card payment...");
	}

	@Override
	public void applyDiscount() {
		IO.println("Applying 10% discount for Credit Card payment");		
	}
}

class UPIPayment  implements Payment
{
	@Override
	public void processPayment() {
		IO.println("Initiating UPI payment");	
		IO.println("Processing UPI payment...");
	}

	@Override
	public void applyDiscount() {
		IO.println("Applying 5% discount for UIP payment");		
	}	
}


package com.aniket.polymorphism;

public class PaymentSystem 
{
	public static void main(String[] args) 
	{
		paymentTechniques(new DebitCard(), new CreditCard(), new VisaCard());
	}
	
	public static void paymentTechniques(PaymentMethod ...payments)
	{
		for(PaymentMethod pay : payments)
		{
			if(pay instanceof DebitCard)
			{
				pay.paymentInfo();
			}
			else if(pay instanceof CreditCard)
			{
				pay.paymentInfo();
			}
			else if(pay instanceof VisaCard)
			{
				pay.paymentInfo();
			}
		}
	}
}

sealed class PaymentMethod permits DebitCard, CreditCard, VisaCard
{
	public void paymentInfo()
	{
		IO.println("Payment successful using Generic method");
	}
}

non-sealed class DebitCard extends PaymentMethod
{
	@Override
	public void paymentInfo()
	{
		IO.println("Payment successful using Debit Card");
	}
}

non-sealed class CreditCard extends PaymentMethod
{
	@Override
	public void paymentInfo()
	{
		IO.println("Payment successful using Credit Card");
	}
}

non-sealed class VisaCard extends PaymentMethod
{
	@Override
	public void paymentInfo()
	{
		IO.println("Payment successful using Visa Card");
	}
}
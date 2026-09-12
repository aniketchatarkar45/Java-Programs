package com.aniket.encapsulation;

public class Inventory 
{
	//Data Hiding
	private String itemName;
	private double pricePerUnit;
	private int quantityInStock;
	
	public Inventory(String itemName, double pricePerUnit, int quantityInStock)
	{
		//variable shadowing
		this.itemName = itemName;
		this.pricePerUnit = pricePerUnit;
		this.quantityInStock = quantityInStock;
	}	

	//Setters & Getters
	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public double getPricePerUnit() {
		return pricePerUnit;
	}

	public void setPricePerUnit(double pricePerUnit) {
		this.pricePerUnit = pricePerUnit;
	}

	public int getQuantityInStock() {
		return quantityInStock;
	}

	public void setQuantityInStock(int quantityInStock) {
		this.quantityInStock = quantityInStock;
	}
	
	public double calculateTotalvalue()
	{
		double totalValue = pricePerUnit * quantityInStock;
		return totalValue;
//		return this.pricePerUnit * this.quantityInStock;
	}	
}

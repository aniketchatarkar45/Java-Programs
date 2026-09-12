package com.aniket.deepCopy;

public class Employee 
{
	private String name;
	private int id;
	private double balance;
	private double civilScore;
	private long mobile;
	private String address;
	
	public Employee(String name, int id, double balance, double civilScore, long mobile, String address) 
	{
		this.name = name;
		this.id = id;
		this.balance = balance;
		this.civilScore = civilScore;
		this.mobile = mobile;
		this.address = address;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public double getCivilScore() {
		return civilScore;
	}

	public void setCivilScore(double civilScore) {
		this.civilScore = civilScore;
	}

	public long getMobile() {
		return mobile;
	}

	public void setMobile(long mobile) {
		this.mobile = mobile;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String toString() 
	{
		return "Employee [name=" + name + ", id=" + id + ", balance=" + balance + ", civilScore=" + civilScore
				+ ", mobile=" + mobile + ", address=" + address + "]";
	}	
}

package com.aniket.record;

public record RecordOuter(String name, int age)
{
	//Inner Class
	class Inner
	{
		String address;

		public Inner(String address) 
		{
			super();
			this.address = address;
		}

		@Override
		public String toString() {
			return "Inner [address=" + address + "]";
		}
	}
}

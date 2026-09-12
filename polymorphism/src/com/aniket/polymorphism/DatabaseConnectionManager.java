package com.aniket.polymorphism;

public class DatabaseConnectionManager {

	public static void main(String[] args) 
	{
		databaseManager(new MySQLDatabase(), new OracleDatabase(), new MongoDatabase());
	}
	
	public static void databaseManager(Database ...databases)
	{
		for(Database data : databases)
		{
			if(data instanceof MySQLDatabase)
			{
				data.connect();
			}
			else if(data instanceof OracleDatabase)
			{
				data.connect();
			}
			else if(data instanceof MongoDatabase)
			{
				data.connect();
			}
		}
	}

}

class Database
{
	public void connect()
	{
		
	}
}

class MySQLDatabase extends Database
{
	@Override
	public void connect()
	{
		IO.println("Connected to MySQL Database.");
	}
}

class OracleDatabase extends Database
{
	@Override
	public void connect()
	{
		IO.println("Connected to Oracle Database.");
	}
}

class MongoDatabase extends Database
{
	@Override
	public void connect()
	{
		IO.println("Connected to MongoDB Database.");
	}
}

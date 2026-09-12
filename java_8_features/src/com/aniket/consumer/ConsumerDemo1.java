package com.aniket.consumer;

import java.util.function.Consumer;

record Movie(String name, String language, double IMDBRating)
{
	
}

public class ConsumerDemo1 
{
	public static void main(String[] args) 
	{
		Consumer<Integer> c1 = (emp) -> IO.println("Integer type : "+emp);
		c1.accept(20);
		
		Consumer<Movie> c2 = (movie) ->
		{
			IO.println("\nMovie Name : "+movie.name());
			IO.println("Language   : "+movie.language());
			IO.println("Rating     : "+movie.IMDBRating());
		};
		
		Movie m = new Movie("Bahubali", "Hindi", 8.2);
		
		c2.accept(m);
	}
}

package com.aniket.reference_type;

class Book 
{
	String author;
	String title;
}

public class refDemo1 {

	public static void main(String[] args) 
	{
		Book[] books = new Book[2];
		books[0] = new Book();
		books[1] = new Book();
		
		books[0].author = "Games Gosling";
		books[0].title = "Java";
		
		books[1].author = "Dennis Retchie";
		books[1].title = "C Programming";
		
		int index = 0;
		
		while(index < books.length)
		{
			IO.print(books[index].title);
			IO.print(" By ");
			IO.print(books[index].author);
			index++;
			IO.println();
		}	
	}
}
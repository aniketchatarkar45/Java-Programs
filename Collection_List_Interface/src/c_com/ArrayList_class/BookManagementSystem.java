package c_com.ArrayList_class;

import java.util.ArrayList;
import java.util.Scanner;

class Book
{
    private String title;
    private String author;
    private long isbn;
    private double price;
    private int quantity;

    public Book(String title, String author, long isbn, double price, int quantity)
    {
        this.title = title;
        this.author = author; 
        this.isbn = isbn;
        this.price = price;
        this.quantity = quantity;
    }

    public String getTitle()
    {
        return this.title;
    }
    public long getIsbn()
    {
        return this.isbn;
    }
    public String getAuthor()
    {
        return this.author;
    }
    public double getPrice()
    {
        return this.price;
    }
    public int getQty()
    {
        return this.quantity;
    }
    
    public void setTitle(String title)
    {
        this.title = title;
    }

    public void setAuthor(String author)
    {
        this.author = author;
    }

    public void setIsbn(long isbn)
    {
        this.isbn = isbn;
    }

    public void setPrice(double price)
    {
        this.price = price;
    }

    public void setQuantity(int quantity)
    {
        this.quantity = quantity;
    }

    public String displayBook()
    {
        return "title="+this.title+", author="+this.author+", isbn="+this.isbn+", price="+this.price+", quantity="+this.quantity;
    }
}

class Library
{
	private ArrayList<Book> books;

    public Library()
    {
        books = new ArrayList<Book>();
    }

    public void addBook(Book book)
    {
    	Book existingBook = searchBookByISBN(book.getIsbn());
    	
        if(existingBook != null)
        {
        	System.out.println("Book with the same ISBN "
                    + book.getIsbn() + " already exists.");
        }else {
            books.add(book);
            System.out.println("Book added successfully.");
        }
    }

     private Book searchBookByISBN(long isbn)
     {
         for(Book book : books)
         {
             if(book.getIsbn() == isbn)
             {
                 return book;
             }
         }
         
         return null;
     }

    public void displayAllBook()
    {
    	for (Book book : books)
        {
            System.out.println(book.displayBook());
        }
    }

    public void updateBookQuantityByISBN(long isbn, int newQuantity)
    {
    	Book book = searchBookByISBN(isbn);
    	
    	if (book != null)
        {
            book.setQuantity(newQuantity);

            System.out.println("Quantity updated successfully.new quantity = "
                    + newQuantity);
        }
        else
        {
            System.out.println("Book with ISBN " + isbn + " not found.");
        }
    }

    public void deleteBookByTitle(String title)
    {
        if(title == null || title.isBlank())
        {
            IO.println("Book Title cannot be blank");
            return;
        }

        for(int i=0; i<books.size(); i++)
        {
        	Book book = books.get(i);
        	
            if(book.getTitle().equals(title))
            {
                books.remove(i);
                System.out.println("Book deleted successfully.");
                return;
            }
        }
        
        System.out.println("Book with title " + title + " not found.");
    }
}

public class BookManagementSystem {
    public static void main(String[] args) 
    {
       Scanner sc = new Scanner(System.in);

       Library lib = new Library();  

       while(true)
       {
    	   IO.println("Enter Your choice : ");
           int choice = sc.nextInt();
           sc.nextLine();
           
           		switch(choice)
           		{
           			case 1 ->
           			{
           				IO.println("Enter Book Name : ");
           				String name = sc.nextLine();
           				
           				IO.println("Enter Author Name : ");
           				String author = sc.nextLine();
           				
           				IO.println("Enter LSBN : ");
           				long lsbn = sc.nextLong();
           				
           				IO.println("Enter Book Price : ");
           				double price = sc.nextDouble();
           				
           				IO.println("Enter Book Quantity : ");
           				int qty = sc.nextInt();

           				lib.addBook(new Book(name, author, lsbn, price, qty));
           			}
           			case 2 ->
           			{
           				lib.displayAllBook();;
           			}
           			case 3 ->
           			{
           				IO.println("Enter LSBN : ");
           				long lsbn = sc.nextLong();
           				
           				IO.println("Enter New Quantity : ");
           				int newQty = sc.nextInt();
           				
           				lib.updateBookQuantityByISBN(lsbn, newQty);
           			}
           			case 4 ->
           			{
                
           			}
           			case 5 ->
           			{
           				System.exit(0);
           			}
           		}
       	}
       
    }
}

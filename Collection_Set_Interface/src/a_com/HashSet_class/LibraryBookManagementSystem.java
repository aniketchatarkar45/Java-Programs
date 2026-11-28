package a_com.HashSet_class;

import java.util.HashSet;
import java.util.Scanner;

class Book
{
    private String isbn;
    private String title;

    public Book(String isbn, String title)
    {
        this.isbn = isbn;
        this.title = title;
    }

    @Override
    public boolean equals(Object obj)
    {
        if(obj instanceof Book)
        {
            Book book = (Book) obj;

            if(this.isbn.equals(book.isbn))
            {
                return true;
            }
        }

        return false;
    }

    @Override
    public int hashCode()
    {
        return isbn.hashCode();
    }

    @Override
    public String toString()
    {
        return "ISBN: " + isbn + ", Title: " + title;
    }
}

class LibraryRegistry
{
    private HashSet<Book> books;

    public LibraryRegistry()
    {
        books = new HashSet<Book>();
    }

    public boolean addBook(Book book)
    {
        boolean isAdded = false;

        if(books.contains(book))
        {
            isAdded = false;
        }
        else
        {
            books.add(book);
            isAdded = true;
        }

        return isAdded;
    }

    public int getTotalBooks()
    {
    	int booksCount = 0;
    	
    	for(Book b : books) {
    		booksCount++;
    	}
    	
    	return booksCount;
    }
    
    public void displayAll()
    {
    	books.toString();
    }
}

public class LibraryBookManagementSystem
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        IO.print("Enter number of books: ");
        int noOfBooks = sc.nextInt();
        sc.nextLine();

        LibraryRegistry registry = new LibraryRegistry();
        
        for(int i=0; i<noOfBooks; i++)
        {
            IO.print("Enter ISBN: ");
            String isbn = sc.nextLine();

            IO.print("Enter title: ");
            String title = sc.nextLine();

            Book book = new Book(isbn, title);

            boolean isAdded = registry.addBook(book);

            if(isAdded)
            {
                IO.println("Book added");
            }
            else
            {
                IO.println("Duplicate book ISBN");
            }
        }
        
        registry.displayAll();
        IO.println("Total Books in Library: " + registry.getTotalBooks());
    }
}
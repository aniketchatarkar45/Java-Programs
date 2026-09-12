package static_factory;

public class BookDetails 
{
	public static void main(String []args)
	{
		
	}
}

class Book
{
	private String title;
	private String author;
	private double price;
	private String category;
	
	private Book(String title, String author, double price, String category) 
	{
		this.title = title;
		this.author = author;
		this.price = price;
		this.category = category;
	}
	
	public static Book createBookObject(String title, String author, double price, String category)
	{
		Book book = new Book(title, author, price, category);
		return book;
	}
	
	public double calculateDiscountPrice()
	{
		double finalBill = this.price;
		
		double discount = switch(category.toLowerCase())
		{
			case "education" -> finalBill * 20;
			case "fiction" -> finalBill * 15;
			case "technology" -> finalBill * 25;
			
			default -> finalBill * 10;
		};
		
		return finalBill - discount;
	}

	@Override
	public String toString() {
		return "Book [title=" + title + ", author=" + author + ", price=" + price + ", category=" + category + "]";
	}
	
	
}
	

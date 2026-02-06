package training;

public class Book {
	private String title;
	private String author;
	private int price;
	
	Book(String title, String author, int price){
		setTitle(title);
		setAuthor(author);
		setPrice(price);
	}
	
	public void displayDetails() {
		System.out.println("Title : " +title);
		System.out.println("Author : " +author);
		System.out.println("Price : " +price);
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}
}

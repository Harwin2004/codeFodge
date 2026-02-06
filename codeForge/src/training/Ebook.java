package training;

public class Ebook extends Book{
	private double fileSize;
	public Ebook(double fileSize, String title, String author, int price) {
		super(title, author, price);
		setFileSize(fileSize);
	}
	public double getFileSize() {
		return fileSize;
	}
	public void setFileSize(double fileSize) {
		this.fileSize = fileSize;
	}
	
	public void displayDetails() {
		super.displayDetails();
		System.out.println("File size : " + fileSize);
	}
}

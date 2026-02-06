package sundayCompareAssignment;

import java.util.Arrays;
import java.util.Comparator;

public class ProductComparator {
	public static void main(String[] args) {
		Product product[] = {
				new Product(101, "Keyboard", 999.99, 4.5),
				new Product(102, "Mouse", 499.50, 4.2),
				new Product(103, "Monitor", 7999.00, 4.7),
				new Product(104, "Printer", 5999.99, 3.9),
				new Product(105, "Webcam", 1299.75, 4.3)
		};
		
		
		System.out.println("\n\t Comparing with price \n");
		ProductPriceComparator ppc = new ProductPriceComparator();
		Arrays.sort(product, ppc);
		
		for(Product p:product) {
			System.out.println(p);
		}
		
		System.out.println("\n\t Comparing with rating \n");
		
		ProductRatingComparator prc = new ProductRatingComparator();
		Arrays.sort(product,prc);
		
		for(Product p:product) {
			System.out.println(p);
		}
		
	}
}

class Product{
	int id;
	String name;
	double price;
	double rating;
	
	public Product(int id, String name, double price, double rating) {
		this.id = id;
		this.name = name;
		this.price = price;
		this.rating = rating;
	}
	
	public String toString() {
        return "Product [ ID=" + id + ", Name=" + name + ", Price=" + price + ", Rating=" + rating + " ]";
    }
}

class ProductPriceComparator implements Comparator{

	@Override
	public int compare(Object o1, Object o2) {
		Product p1 = (Product) o1;
		Product p2 = (Product) o2;
		return Double.compare(p1.price, p2.price);
	}
	
}

class ProductRatingComparator implements Comparator{

	@Override
	public int compare(Object o1, Object o2) {
		Product p1 = (Product) o1;
		Product p2 = (Product) o2;
		return Double.compare(p2.rating, p1.rating);
	}
}
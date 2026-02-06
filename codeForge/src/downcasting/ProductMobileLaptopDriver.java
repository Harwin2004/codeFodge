package downcasting;

import java.util.Scanner;

public class ProductMobileLaptopDriver {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("1. Mobile");
		System.out.println("2. Laptop");
		System.out.println("Select the Product Type: ");
		int ch=sc.nextInt();
		Product p1=null;
		switch(ch) {
		case 1:
			{	
				System.out.println("Enter Brand: ");
				String brand=sc.next();
				System.out.println("Enter Price: ");
				double price=sc.nextDouble();
				System.out.println("Enter Display Size: ");
				double dsize=sc.nextDouble();
				System.out.println("Enter Ram: ");
				int ram=sc.nextInt();
				System.out.println("Enter Rom: ");
				int rom=sc.nextInt();
				p1=new Mobile(brand, price, dsize, ram, rom);
				break;
			}
			
		case 2: 
			System.out.println("Enter Brand: ");
			String brand=sc.nextLine();
			System.out.println("Enter Price");
			double price=sc.nextDouble();
			System.out.println("Enter Windows Version: ");
			String ver=sc.nextLine();
			System.out.println("Enter Battery Capacity: ");
			int bcap=sc.nextInt();
			p1=new Laptop(brand, price, ver, bcap);
			break;
		
		default: 
			System.out.println("Invalid Input.");
		}
		if(p1 instanceof Mobile)
		{	
			((Mobile) p1).displayDetails();
		}
		else
		{
			((Laptop) p1).displayDetails();
		}
		
	}

}

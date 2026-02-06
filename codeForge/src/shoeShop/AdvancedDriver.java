package shoeShop;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class AdvancedDriver {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Shoe> shoes = new ArrayList<Shoe>(Arrays.asList(
				new Shoe(499.0,8,"Nike","Boot"),
				new Shoe(1200.9,9,"LV","Formals"),
				new Shoe(378.90,7,"Nike","Party Wear"),
				new Shoe(378.90,9,"Nike","Sports"),
				new Shoe(718.10,7,"Addidas","Sports"),
				new Shoe(3999.00,9,"Addidas","Party Wear"),
				new Shoe(678.90,7,"Rebook","Party Wear"),
				new Shoe(1908.90,10,"Rebook","Formal"),
				new Shoe(1499.99,9,"Addidas","Boot"),
				new Shoe(699,7,"Rebook","Party Wear"),
				new Shoe(378.90,9,"Addidas","Party Wear")
		));
		
		
		shoes.sort(null);
		
		for(Shoe s:shoes) {
			System.out.println(s);
		}
		
		System.out.println("\n 1.Addidas \n 2.Nike \n 3.Rebook \n 4.LV");
		System.out.print("\nEnter the brand number you need => ");
		int index = 4;
		int choise = typeCheck(sc);
		choise = check(choise, index+1, sc);
		System.out.println();
		String userBrand = "";
		
		switch(choise) {
			case 1:
				userBrand = "Addidas";
				break;
			case 2:
				userBrand = "Nike";
				break;
			case 3:
				userBrand = "Rebook";
				break;
			case 4:
				userBrand = "LV";
				break;
		}
		
		for(Shoe s:shoes) {
			if(s.getBrand().equals(userBrand)) {
				System.out.println(s);
			}
		}
		
		
		System.out.println("\n For sorting");
		System.out.println(" 1.price \n 2.size \n 3.type");
		System.out.print(" Sorting you need = > ");
		
		index=3;
		choise = typeCheck(sc);
		choise = check(choise, index+1, sc);
		String element = "";
		
		switch(choise) {
		case 1:
			element = "price";
			break;
		case 2:
			element = "size";
			break;
		case 3:
			element = "type";
			break;
		}
		System.out.println("\n For prdering");
		System.out.println(" 1.Acending \n 2.Decending");
		System.out.print("\n order you need => ");
		index =2;
		int order = typeCheck(sc);
		order = check(order, index+1, sc);
		System.out.println();
		
		if(element.equals("price")) {
			
			if(order == 1)  shoes.sort(new PriceComparatorAcending());
			else if(order == 2)  shoes.sort(new PriceComparatorDecending());
			
		}else if(element.equals("size")) {
			
			if(order == 1)  shoes.sort(new SizeComparatorAcending());
			else if(order == 2)  shoes.sort(new SizeComparatorDecending());
			
		}else if(element.equals("type")) {
			
			if(order == 1)  shoes.sort(new TypeComparatorAcending());
			else if(order == 2)  shoes.sort(new TypeComparatorDecending());
			
		}
		
		index = 1;
		for(Shoe s:shoes) {
			if(s.getBrand().equals(userBrand)) {
				System.out.println(index + " => " + s);
				index++;
			}
		}
		
		System.out.print("\nEnter the product you need to buy => ");
		choise = typeCheck(sc);
		choise = check(choise, index, sc);
		
		
		Shoe userBought = null;
		
		System.out.println("\n\tYou have sucessfull bought the product");
		System.out.println("\n\t\tProduct detail\n");
		
		index = 0;
		for(Shoe s:shoes) {
			if(s.getBrand().equals(userBrand)) {
				if(index == choise-1) {
					userBought = s;
				}
				index++;
			}
		}
		System.out.println(userBought);
		
		System.out.print("\n\n\t\tRemaining product\n\n");
		shoes.remove(userBought);
		
		for(Shoe s:shoes) {
			System.out.println(s);
		}
	}
	
	public static int check(int choise, int index, Scanner sc) {
		try {
			if(choise >= index) {
				System.err.println("\t You have entered a invalid choise");
				throw new OrderException("Enter the right choise");
			}
		}catch(OrderException e) {
			System.out.print("Enter the right choise => ");
			choise = typeCheck(sc);
			return choise = check(choise, index, sc);
		}
		return choise;
	}
	
//	public static int typeCheck(Scanner sc) {
//		try {
//			Object value = sc.nextInt();
//			if(value instanceof Integer) {
//				return (int)value;
//			}else if(value.equals('r') || value.equals('R')) {
//				System.exit(0);
//			}else {
//				System.err.println("\t Please enter a integer type value");
//				throw new IncorrectTypeException("");
//			}
//		}catch(IncorrectTypeException e) {
//			System.out.println("Enter a integer type value => ");
//			return typeCheck(sc);
//		}
//		return 0;
//	}
	
	public static int typeCheck(Scanner sc) {
		String value = sc.nextLine();
		try {
			return Integer.parseInt(value);
		}catch(Exception e) {
			if(value.length() == 1) {
				char ch = Character.toLowerCase(value.charAt(0));
				if(ch == 'q') System.exit(0);
			}
			System.out.println("\t\u001B[31mPlease enter an integer value!\u001B[0m");
		}
		System.out.print("Enter a integer type value => ");
		return typeCheck(sc);
	}
}
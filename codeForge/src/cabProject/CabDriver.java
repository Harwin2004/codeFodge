package cabProject;

import java.util.Scanner;

public class CabDriver {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);

		{
			System.out.println(" ----- Welcome to Capgemini Cab Services ----- ");
		}
		
		System.out.println("Choose the option: ");
		System.out.println("1. Rapido Bike");
		System.out.println("2. Ola Car");
		System.out.println("3. Uber Auto");
		
		int opt=sc.nextInt();
		
		Cab c1=null;
		
		switch(opt)
		{
			case 1:
			{
				c1= new RapidoBike(true);
			}
			break;
			
			case 2:
			{
				c1= new OlaCar(true);
			}
			break;
			
			case 3:
			{
				c1= new UberAuto(true);
			}
			break;
			
			default:
				System.out.println(" Invalid Option ");
				
		}
		try {
		    c1.booking();
		} catch (NullPointerException e) {
		    System.out.println("Booking failed: No cab selected");
		}
	}

}

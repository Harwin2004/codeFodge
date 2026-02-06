package movie;

public class Driver {
	public static void main(String[] args) {
		HorrorMovie h1 = new HorrorMovie();
		Movie m1 = h1;
		
		System.out.println(m1.getTitle());
		
		HorrorMovie h2 = (HorrorMovie) m1;
		
		System.out.println(h2.isRomance());
		
	}
}

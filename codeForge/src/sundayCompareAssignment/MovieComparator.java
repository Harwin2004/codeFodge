package sundayCompareAssignment;

import java.util.Arrays;
import java.util.Comparator;

public class MovieComparator {
	public static void main(String[] args) {
		Movie movie[] = {
				new Movie("Inception", 2010, 8.8),
				new Movie("The Dark Knight", 2008, 9.0),
				new Movie("Interstellar", 2014, 8.6),
				new Movie("Parasite", 2019, 8.5),
				new Movie("The Godfather", 1972, 9.2)
		};
		
		System.out.println("\n\t Sorting with name \t\n");
		MovieNameComparator mnc = new MovieNameComparator();
		Arrays.sort(movie, mnc);
		for(Movie m : movie) {
			System.out.println(m);
		}
		
		
		System.out.println("\n\t Sorting with year \t\n");
		MovieYearComparator myc = new MovieYearComparator();
		Arrays.sort(movie, myc);
		for(Movie m : movie) {
			System.out.println(m);
		}
		
		System.out.println("\n\t Sorting with rating \t\n");
		MovieRatingComparator mrc = new MovieRatingComparator();
		Arrays.sort(movie, mrc);
		for(Movie m : movie) {
			System.out.println(m);
		}
	}
}

class Movie{
	String name;
	int year;
	double rating;
	
	Movie(String name, int year, double rating){
		this.name = name;
		this.year = year;
		this.rating = rating;
	}
	
	public String toString() {
	    return "Movie [ Name=" + name + ", Year=" + year + ", Rating=" + rating + " ]";
	}
}

class MovieYearComparator implements Comparator{

	@Override
	public int compare(Object o1, Object o2) {
		Movie m1 = (Movie) o1;
		Movie m2 = (Movie) o2;
		return Integer.compare(m1.year, m2.year);
	}
	
}

class MovieRatingComparator implements Comparator{

	@Override
	public int compare(Object o1, Object o2) {
		Movie m1 = (Movie) o1;
		Movie m2 = (Movie) o2;
		return Double.compare(m1.rating, m2.rating);
	}
}

class MovieNameComparator implements Comparator{

	@Override
	public int compare(Object o1, Object o2) {
		Movie m1 = (Movie) o1;
		Movie m2 = (Movie) o2;
		return m1.name.compareTo(m2.name);
	}
}











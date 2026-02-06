package circle;

public class circleUtility {

	public static void circumfurence(circleParameter c) {
		System.out.println(2 * 3.14 * c.getRadius());
	}
	
	public static void area(circleParameter c) {
		System.out.println(3.14 * c.getRadius() * c.getRadius());
	}
	
	public static void diameter(circleParameter c) {
		System.out.println(2 * c.getRadius());
	}
}

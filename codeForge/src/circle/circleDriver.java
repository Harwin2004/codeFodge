package circle;

public class circleDriver {
	public static void main(String[] args) {
		circleParameter c = new circleParameter();
		c.setRadius(5);
		
		circleUtility.circumfurence(c);
		circleUtility.diameter(c);
		circleUtility.area(c);
	}
}

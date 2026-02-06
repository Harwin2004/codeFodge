package doute;

public class Driver {
	public static void main(String[] args) {
		Third three = new Third();
		three.display();
		
		Second two = three;
		two.display();
	}
}

package InstanceOf;

public class Main {
	public static void main(String[] args) {
		E e1 = new E();
		System.out.println(e1 instanceof A);
		//System.out.println(e1 instanceof B);
		
		
	}
}



class A{
	
}
class B extends A{
	
}
class C extends A{
	
}
class D extends C{
	
}
class E extends D{
	
}

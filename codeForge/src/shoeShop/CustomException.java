package shoeShop;

class OrderException extends Exception{
	public OrderException(String str) {
		super(str);
	}
}

class IncorrectTypeException extends Exception{
	public IncorrectTypeException(String str) {
		super(str);
	}
}
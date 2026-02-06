package training;

public class bottest {
	public static void main(String[] args) {
		int arr [] = {1,2,3,4,5,6,7,8,9,10,11};
		int maxPrime = -1;
		for(int n : arr) {
			if(isPrime(n)) maxPrime = n;
		}
		
		int temp = maxPrime;
		StringBuilder binary = new StringBuilder();
		while(maxPrime!=0) {
			if(isEven(maxPrime)) binary.append("0");
			else binary.append("1");
			maxPrime/=2;
		}
		binary = binary.reverse();
		
		int oneCount = 0;
		for(char ch : binary.toString().toCharArray()) {
			if(ch == '1')  oneCount++;
		}
		
		
		System.out.println("Largest prime number in the array => " + temp);
		System.out.println("binary of the number "+ temp + " is " + binary);
		System.out.println("Number of one's in the binary is " + oneCount);
		System.out.println("So the number is " + (isEven(oneCount) ? "good" : "bad"));
		
	}
	
	public static boolean isPrime(int n) {
		for(int i=2 ; i<n/2 ; i++) {
			if(n%i ==0) return false;
		}
		return true;
	}
	
	public static boolean isEven(int n) {
		if (n%2 == 0) return true;
		else return false;
	}
}

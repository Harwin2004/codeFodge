package leetCode;

public class No860 {
	public static void main(String[] args) {
		int bills[] = {5,5,10,20,5,5,5,5,5,5,5,5,5,10,5,5,20,5,20,5};
		
		int bill5 = 0;
		int bill10 = 0;
		
		for(int a : bills) {
			if(a == 5) bill5++;
			if(a == 10) {
				if(bill5 == 0) {
					System.out.println("hi");
					return;
				}
				bill5--;
				bill10++;
			}
			if( a == 20) {
				if(bill5 >3) bill5-=3;
				else if(bill5 >0 && bill10 >0) {
					bill5--;
					bill10--;
				}else {
					System.out.println("hello");
					return;
				}
			}
		}
		System.out.println(true);
	}
}
//sucessfull
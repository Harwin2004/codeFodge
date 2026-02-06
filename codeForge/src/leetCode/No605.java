package leetCode;

public class No605 {
	public static void main(String[] args) {
		int flowerbed[] = {1,0,0,0,0,1};
		int n = 2;
		
		int count = 0;
		int avalible = 0;
		for(int i=0 ; i<flowerbed.length ; i++) {
			int a = flowerbed[i];
			if(a == 1) count = 0;
			else if(a == 0 && count == 1) count = 0;
			else if(i != flowerbed.length-1 && a == 0 && flowerbed[i+1] == 1) count =0;
            else if(i != 0 && a == 0 && flowerbed[i-1] == 1) count = 0;
			else{
				count++;
				avalible++;
			}
		}
		System.out.println(avalible);
		System.out.println(n);
		if(avalible >= n )System.out.println(true);
		else System.out.println(false);
	}
}
//sucessfull
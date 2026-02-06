package jandeep;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StreamTraining {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<Integer>(Arrays.asList(1,2,3,4,5,6,7,8,9));
		
		list.stream().map((n) -> n*1.0 ).forEach(System.out :: println);
	
		System.out.println();
	}
}

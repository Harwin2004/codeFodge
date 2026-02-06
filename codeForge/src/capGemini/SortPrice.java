package capGemini;

import java.util.Comparator;

public class SortPrice implements Comparator<mobile>{

	@Override
	public int compare(mobile o1, mobile o2) {
		// TODO Auto-generated method stub
		return Double.compare(o1.price, o2.price);
	}

}

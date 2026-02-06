package capGemini;

import java.util.Comparator;

public class sortColor implements Comparator<mobile> {

	@Override
	public int compare(mobile o1, mobile o2) {
		// TODO Auto-generated method stub
		return o1.color.compareTo(o2.color);
	}

}

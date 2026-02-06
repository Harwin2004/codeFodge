package school;

import java.util.Comparator;

public class AverageComparator implements Comparator<Students>{

	@Override
	public int compare(Students o1, Students o2) {
		double avg1 = o1.average();
		double avg2 = o1.average();
		return Double.compare(avg1, avg2);
	}
	
}

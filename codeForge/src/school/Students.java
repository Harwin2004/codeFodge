package school;

import java.util.Arrays;

public class Students {
	String name;
	int id;
	int[] mark = new int[3];
	
	Students(String name , int id, int[] mark){
		this.name = name;
		this.id = id;
		this.mark = mark;
	}
	
	double average() {
		int sum =0;
		
		for(int i=0 ; i<mark.length ; i++) {
			sum +=mark[i];
		}
		return sum/mark.length;
	}

	@Override
	public String toString() {
		return "Students [name=" + name + ", id=" + id + ", mark=" + Arrays.toString(mark) + "]";
	}
}

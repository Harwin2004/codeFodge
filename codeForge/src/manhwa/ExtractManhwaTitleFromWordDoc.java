package manhwa;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ExtractManhwaTitleFromWordDoc {
	public static void main(String[] args) throws IOException {
		String text = Files.readString(Path.of("C:\\Users\\HARWIN S\\Desktop\\manhwa.txt"));

		List<String> list = new ArrayList<String>();
		String[] arr = text.split("\n");
		int count = 0;
		for(int i=0 ; i<arr.length-1 ; i++) {
			if(arr[i].equals(arr[i+1]) && !arr[i].trim().endsWith("mo")) {
				list.add(arr[i]);
			}
		}
		
		System.out.println(list);
		System.out.println(list.size());
	}
}

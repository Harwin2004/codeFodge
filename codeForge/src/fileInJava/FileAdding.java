package fileInJava;

import java.io.*;

public class FileAdding {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		File f1 = new File("C:\\Users\\HARWIN S\\Desktop\\File java/Hartin.txt");
		f1.createNewFile();
		FileOutputStream o = new FileOutputStream(f1);
//		o.write('i');
		ObjectOutputStream output = new ObjectOutputStream(o);
		output.writeObject("hello_");
		output.writeObject("world");
		
		FileInputStream i = new FileInputStream(f1);
//		int ch  =i.read();
//		while(ch != -1) {
//			System.out.println((char) ch);
//			ch  =i.read();
//		}
		
		ObjectInputStream input = new ObjectInputStream(i);
		Object obj = input.readObject();
		String s = (String) obj;
		while(obj != null) {
			System.out.println(s);
			System.out.println(s.length());
			obj = input.readObject();
			s = (String) obj;
		}
	}
}

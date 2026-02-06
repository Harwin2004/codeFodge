package training;

public class Summa {
	public static void main(String[] args) {
		int start = 0;
		int end = 10;
		
		Thread t1 = new Thread(() -> {
			for(int i = start ; i<=end ; i++) {
				System.out.print(i*i + "  ");
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});
		
		Thread t2 = new Thread(() -> {
			for(int i = start ; i<=end ; i++) {
				System.out.println(i*i*i + " ");
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});
		t1.start();
		t2.start();
	}
}

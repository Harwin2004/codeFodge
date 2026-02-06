package training;

class Main {
    public static void main(String[] args) throws InterruptedException {
        int a=1;
        int b=10;
        for(int i=a;i<=b;i++){
            final int n = i;
            Thread t = new Thread(() -> {
                if(isPrime(n)) {
                	System.out.println(n);
                }
            });
            t.start();
            t.join();
        }
        
        
    }
    public static boolean isPrime(int n){
        if(n == 1) return false;
        for(int i=2;i<n;i++){
            if(n % i == 0) return false;
        } 
        
        return true;
    }
}
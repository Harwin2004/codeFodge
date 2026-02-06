package exceptionHandling;

import java.util.Arrays;

public class FinallyBlockTrial{
	 public static void main(String[] args) throws InvalidAge{
//	        int age=17;
//	        if(age>=18){
//	            System.out.println("Eligible");
//	        }
//	        else{
//	           
//	        }
//	        
//	        InvalidAge ia1 = new InvalidAge("bot");
//	        
//	        InvalidAge[] IA = {new InvalidAge("1"), new InvalidAge("2"), new InvalidAge("3"), new InvalidAge("4")};
//	        
//	        InvalidAge ia2 = IA[3];
//	        
//	        for(int i=0; i<IA.length ; i++) {
//	        	
//	        }
//	        
//	        System.out.println(Arrays.toString(IA));
		 
		 InvalidAge ia1 = new InvalidAge("hello");
		 InvalidAge ia2 = new InvalidAge("hello1");
		 InvalidAge[] arr = {ia1,ia2};
		 
		 String str = Arrays.toString(arr);
		 System.out.println(str);
		 
	        

	    }
}
class InvalidAge extends Throwable{
	
	String name;
	
    InvalidAge(String str){
        this.name = name;
    }
    
    
    void lats() {
    	System.out.println("back workout");
    }
}
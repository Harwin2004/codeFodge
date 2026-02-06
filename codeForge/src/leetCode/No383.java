package leetCode;

public class No383 {
	public static void main(String[] args) {
		String r = "fihjjjjei";
		String m = "hjibagacbhadfaefdjaeaebgi";
		System.out.println(canConstruct(r, m));
	}
	public static boolean canConstruct(String ransomNote, String magazine) {
		
		if(new StringBuilder(magazine).reverse().toString().equals(ransomNote)) {
			System.out.println("hello");
			return true;
		}
        for(int i=0 ; i<ransomNote.length() ; i++){
            char ch = ransomNote.charAt(i);
            if(magazine.contains(ch + "")){
                magazine = new StringBuilder(magazine).replace(i, i+1, "_").toString(); 
            }else return false;

        }
        
        System.out.println("bye");
        return true;
    }
}
//incomplete
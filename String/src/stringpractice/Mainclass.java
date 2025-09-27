package stringpractice;

public class Mainclass {

	public static void main(String[] args) {
		String str = "madam";
		
		char [] charArray = str.toCharArray();
		
        int left=0;
        int right = charArray.length-1;
        
        boolean isprime = true;
        
        while(right>left) {
        	if(str.charAt(left)!=str.charAt(right)) {
        		isprime = false;
        		break;
        	}
        	
			 left++;
			 right--;
		 }
        
	}
	 
}

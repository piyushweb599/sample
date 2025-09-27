package normalbuffer;

public class Main3 {

	public static void main(String[] args) {
		// Converting give string into char array
       String s1 = "Welcome";
       
       //checking if element present in array or not
       char ch [] = s1.toCharArray();
       
       char ab = 'l';
       
       int index = 0;
       
       for(int i=0; i<ch.length;i++) {
    	   if(ab == ch[i]) {
    		   index = i;
    		   break;
    	   }
       }
       System.out.println(ab + " char is present at index: " + index);
	}

}

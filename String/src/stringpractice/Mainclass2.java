package stringpractice;

public class Mainclass2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       String str = "Welcome";
       StringBuilder upperStr = new StringBuilder();
       
       for(char ch: str.toCharArray()) {
    	   
    	   if((ch>='a') && (ch<='z')) {
    		   upperStr.append((char) (ch-32));   
    	   }
    	   
    	   else {
    		   upperStr.append(ch);
    	   }
       }
       
       System.out.println("uppercase : " + upperStr);
	}

}

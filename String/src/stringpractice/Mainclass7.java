package stringpractice;

public class Mainclass7 {

	public static void main(String[] args) {
		
       String str = "Welcome";
       
       char[] ch = str.toCharArray();
       
       char first = str.charAt(0);
       
       char last = str.charAt(str.length()-1);
       
       System.out.println("first character is: " +  first);
       System.out.println("last character is: " + last);
       
}
}
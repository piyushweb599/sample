package samplestring;

public class ContainsMethod {

	public static void main(String[] args) {
		
		String s1 = "Hello World";
		System.out.println(s1);
		
		//here we are doing concatination
		s1 =  s1.concat(" Java world");
		System.out.println(s1);
		
		//converting give string to character array
		char ch [] = s1.toCharArray();
          for(char c: ch) {
        	  System.out.print(c + " ");
          }
          
          System.out.println(); 
          //convert the given array to upper or lower case
          System.out.println(s1.toLowerCase());
          System.out.println(s1.toUpperCase());
          
          //to check whether the given element or string is present or not 
          //if present gives true or if absent gives false
          System.out.println(s1.contains("Java"));
          System.out.println(s1.contains("JAVA"));
          
	}

}

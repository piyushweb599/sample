package normalbuffer;

public class Main1 {

	public static void main(String[] args) {
		String s1 = "   Helloworld";
		System.out.println(s1);
        
		//use of trim method
		s1=s1.trim();
		System.out.println(s1);
		
		//accessing the character at index 2
		System.out.println(s1.charAt(2));
		
		//checking wheater the string ends with if yes then return true else false
		System.out.println(s1.endsWith("rld"));
		
		//checking wheater the string starst with if yes then return true else false
		System.out.println(s1.startsWith("Hello"));
		
		//checking the index of char in string
		System.out.println(s1.indexOf('e'));
		
		//checking if the string is blank return true or false as per situation
		System.out.println(s1.isBlank());
		
		//checking if the string is empty
		System.out.println(s1.isEmpty());
		
		//checking the last index 
		System.out.println(s1.lastIndexOf('o'));
		
		//replace th
		System.out.println(s1.replace("Hello" , "Byee"));
		
	}

}

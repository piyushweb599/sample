package normalbuffer;

public class Main4 {

	public static void main(String[] args) {
		// String BUFFER
		
		//here we can modify or change or object 
		StringBuffer s1 = new StringBuffer("Rose");//it is the additional capacity
		System.out.println(s1);
		s1.append(" is a flower");
		System.out.println(s1);
		//by default capacity is 16 and plus additional capacity which is present at string
		System.out.println(s1.capacity());
        
		
		StringBuffer s2 = new StringBuffer("Black");//it is the additional capacity
		System.out.println(s2);
		s2.append(" is a color");
		System.out.println(s2);
	}

}

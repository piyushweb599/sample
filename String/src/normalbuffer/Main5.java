package normalbuffer;

public class Main5 {

	public static void main(String[] args) {
		StringBuffer s1 = new StringBuffer();//it is the additional capacity
		System.out.println(s1.capacity());
		
		s1.append(" is a flower");//it also measure space as character
		System.out.println(s1.length());
		
		System.out.println(s1.capacity()); // 34 (16*2+2)
		//old capacity * 2 + 2

	}

}

 package samplestring;

public class ReverseString {

	public static void main(String[] args) {
		String sc = new String("Piyush");
		String rs = "";
		
		for (int i = sc.length() - 1; i >= 0; i--) {
            rs =  rs + sc.charAt(i);
        }

        System.out.println("Reversed String: " + rs);

	}

}

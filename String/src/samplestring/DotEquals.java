package samplestring;

public class DotEquals {

	public static void main(String[] args) {
		String s1 = "abc";
		String s2 = "abc";
		String s3 = "ABC";
		// double == is used to check the address of the two strings
		// and give output in boolean
		// address of two string is equals but not equals to third one
		
		System.out.println(s1 == s2);
		System.out.println(s1 == s3);
		
		// now we are checking with the help of .equals
		// it give output in boolean
		
		System.out.println(s1.equals(s3));
		
		// here we are ignoring upper and lowercase
        System.out.println(s1.equalsIgnoreCase(s3));
	}

}

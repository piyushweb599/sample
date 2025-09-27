package stringpractice;

public class ReverseString {

	public static void main(String[] args) {
		 String string = "Welcome";
		 
		 char ch [] = string.toCharArray();
		 
		 int left = 0;
		 int right = ch.length - 1;
		 
		 while(right>left) {
			 char temp = ch[left];
			 ch[left] = ch[right];
			 ch[right] = temp;
			 left++;
			 right--;
		 }
		 // it gives address
         System.out.println("Reverse of Given String: " + ch);
         
         //it gives new string having output welcome
         System.out.println("reverse of given string: "+ new String(ch));
	}

}

package logical;

public class stringPalindrome {
	
	public static void main(String[] args) {
		
		String name="mabam";
		
		String reverse ="";
		
		for(int i=name.length()-1;i>=0;i--) {
			reverse=reverse+name.charAt(i);
	
		} System.out.println(reverse);
	
	
		
	if(name.equals(reverse)) {
		
		System.out.println("This is a palindrome");
		
	     } else {
	    	 
	    	 System.out.println("This is not Palindrome");
	     }
		
	}

}


package functional;

public class Test {
	
	// public - Access modifier
	// String - return type
	// data - method name
	// input - parameters
	// {} - method body
	// return - return statement
	// "Teja IT" - return value
	
	
	
	
	public String data(String input) {
		
		return "Teja IT"+input;
		
		
	}
	
    public static void main(String[] args) {
	
    	Test t1=new Test();
    	
    	System.out.println(t1.data("Your Java Stop!"));
    	
}
}

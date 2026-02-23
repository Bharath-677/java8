package streams;

import java.util.Optional;

public class OptionalTest {
	
	public static void main(String[] args) {
		
		// To avoid the null cheeck and null pointer exception 
		
		
	   // Optional<String> opt1=Optional.of(null);
	   //	System.out.println(opt1);
		
		Optional<String> opt2=Optional.ofNullable(null);
		System.out.println(opt2);
		
		String s="java";
		
		if(s!=null) {
			System.out.println(s.toUpperCase());
		}else {
			System.out.println("data is getting null");
		}
		if(opt2.isPresent()) {
			
		} else {
			
			
		}
		Object opt3=Optional.ofNullable("Java").orElse("data is getting null");
		
		System.out.println(opt3);
		
		
		Object opt4=Optional.ofNullable(null).orElseThrow(()-> new RuntimeException("data is getting null"));
				System.out.println(opt4);
				
	}

}

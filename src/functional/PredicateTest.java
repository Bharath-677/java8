package functional;

import java.util.function.Predicate;

public class PredicateTest {
	
	
	// it is a functional interface 
	// it always return boolean values
	// it has test();
	
	public static void main(String[] args) {
		
		Predicate<Integer> p1=new Predicate<Integer>() {
			
			@Override
			public boolean test(Integer t) {
				
				return 10/5==2;
			}
		};
		System.out.println(p1.test(10));
		
		
		
	Predicate<String> p2=new Predicate<String>() {
			
			@Override
			public boolean test(String t) {
				
				return t.length()==7;
			}
		};
		System.out.println(p2.test("Bharath"));
		
		
		
		
	}
	

}

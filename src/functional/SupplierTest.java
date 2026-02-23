package functional;

import java.util.function.Supplier;

public class SupplierTest {
	
	// it is functional interface 
	// it don't take any input .but return some value
	// it has get ();
	
	public static void main(String[] args) {
		
		Supplier<Integer> s1=new Supplier<Integer>() {
			
			@Override
			public Integer get() {
				
				return 5*5;
			}
		};
		System.out.println(s1.get());
		
		
	Supplier<Integer> s2= () ->  7*7;
			
		
		System.out.println(s2.get());
		
	}
	
	

}

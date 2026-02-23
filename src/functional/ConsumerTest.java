package functional;

import java.util.function.Consumer;

public class ConsumerTest {
	
	// it is a functional interface
	// it take some input but don't return any value
	// it containts  accept();
	
	public static void main(String[] args) {
		
		Consumer<String> con=new Consumer<String>() {
			
			@Override
			public void accept(String t) {
				
				System.out.println(t);
				
			}
		};
		con.accept("Bharath");
		
		System.out.println("======================");
		
		
		
		Consumer<String> con2= t -> System.out.println(t);
		
		                 con2.accept("Manjith");
		
		System.out.println("================ ");
		                 
       Consumer<String> con3= t -> System.out.println(t);
		                                  
       
                       con3.accept("Naveen");
		
		
		
		
	}

}

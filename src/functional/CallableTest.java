package functional;

import java.util.concurrent.Callable;

public class CallableTest {
	
	
	public static void main(String[] args) throws Exception {
		
		Callable<Integer > c1=new Callable<Integer>() {
			
			@Override
			public Integer call() throws Exception {
			
				
				return 5*5;
			}
		};
		Integer value=c1.call();
		System.out.println(value);
		
	
		System.out.println("================================");
		
   Callable<Integer > c2= () -> 10*5;
			
		Integer value2=c2.call();
		System.out.println(value2);
		
		
		
		
	}

}

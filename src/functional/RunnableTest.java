package functional;


public class RunnableTest {
	
	
	public static void main(String[] args) {
	Runnable r1=new Runnable() {
		
		@Override
		public void run() {
			System.out.println("run method");
			
		}
	};	 
	     r1.run();
	     
	     
	     Runnable r2=new Runnable() {
	 		
	 		@Override
	 		public void run() {
	 			System.out.println("run method");
	 			
	 		}
	 	};	 
	 	     r2.run();
	 	          
	
	}

}

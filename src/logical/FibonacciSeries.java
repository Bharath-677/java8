package logical;

public class FibonacciSeries {
	
	public static void main(String[] args) {
		// 0 1 1 2 3 5 8 13
		int num =10;
		
		int a=0;  // 1 1  2 3 5  8  13  21
		int b=1;  // 1 2 3  5 8  13  21  
		int c=1;  // 2 3 5  8 13 21 
		
		for(int i=0;i<=num;i++) {
			System.out.println(a);
			
			a=b;
			b=c;
			c=a+b;
			
			
		}
		
	}

}

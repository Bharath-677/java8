package functional;


@FunctionalInterface
public interface Razopay {
	
	public abstract String payment() ;
	
	public static void main(String[] args) {
		
		Razopay r1=new Razopay() {

			@Override
			public String payment() {
				
				return "Payment sucess";
			}
			
			
		};
		
		String status=r1.payment();
		System.out.println(status);
		
		System.out.println("=========== lamda ===============");
		
		

		Razopay r2= () ->  "Payment sucess";
			
		String status2=r2.payment();
		System.out.println(status2);
		
		

		Razopay r3= ()-> "Payment sucess";
			
		
		String status3=r3.payment();
		System.out.println(status3);
		
		
		
		
		
		
		
		
		
		
		
		
	}
		
		
	

}

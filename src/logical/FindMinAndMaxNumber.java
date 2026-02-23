package logical;

public class FindMinAndMaxNumber {
	
	public static void main(String[] args) {
		
		int arr[] = {12,9,27,34,25,7,15,55,5,3};
		int min=arr[0];
		int max=arr[0];
		
		for(int i=1; i<arr.length;i++) { // 9,27,34,25,7,15,55,5,3
	
			
			if(min>arr[i]) {
				min=arr[i];
				// 12>9=true,  9>34= false,  9>25= false
				
			} else if(max<arr[i]) {
				
				max=arr[i];
				// 12<9=false, 12<27=true,  27<34=true,
				
			}
			
			
		}
		System.out.println(min);
		System.out.println(max);
	}

}

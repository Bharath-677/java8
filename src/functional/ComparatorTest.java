package functional;

import java.util.Comparator;

public class ComparatorTest {

	
	public static void main(String[] args) {
		
		
		Comparator<String> ct=new Comparator<String>() {
			
			@Override
			public int compare(String  o1, String o2) {
				
				return o1.compareTo(o2);
			}
		};
		
       int value=ct.compare("bharath", "Naveen");
	System.out.println(value);	
	}
	
}

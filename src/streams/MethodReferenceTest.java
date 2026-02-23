package streams;

import java.util.Arrays;
import java.util.List;



public class MethodReferenceTest {
	
	public static void main(String[] args) {
		
		
		
		List<Integer> list=Arrays.asList(12,13,2,6,15,4,8,10);
		
		list.stream().filter(x->x%2==0).map(x->+2).forEach(System.out::println);
		
		
		System.out.println("============== using static method ======================");
		// using lambda
		list.stream()
		.filter(x->Reference.even(x))
		.map(x->Reference.addition(x))
		.forEach(System.out::println);
		
		
		list.stream()
		.filter(Reference::even)
		.map(Reference::addition)
		.forEach(System.out::println);
		
		System.out.println("====================== using instance methods ============================");
		Reference ref=new Reference();
		// using lambda
		 list.stream()
		.filter(x-> ref.odd(x))
		.map(x->ref.multiply(x))
		.forEach(System.out::println);
		
		
		 list.stream()
		.filter(ref::odd)
		.map(ref::multiply)
		.forEach(System.out::println);
		
		 System.out.println("====================== arbitory method reference============================");
		 
		 List<String> list2=Arrays.asList("ramu","somu","suresh","ramesh","suresh");
		 
		 list2.stream()
		 .filter(x->x.contains("u"))
		 .map(x->x.toUpperCase())
		 .forEach(System.out::println);
		 
		 
		 list2.stream()
		 .filter(x->x.contains("u"))
		 .map(String::toUpperCase)
		 .forEach(System.out::println);
		 
		 
		 System.out.println("=================== new object=========================");
		 
		 //Function<Integer, Student> fun=new Student(t);
		 
		 Function<Integer, Student> fun= Student new;
		 Student stu=fun.apply(101);
		 System.out.println(stu);
		 
		 
	}  
	

}

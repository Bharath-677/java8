package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StringStreamsTest {
	
	public static void main(String[] args) {
		
		List<String>list=Arrays.asList("Bharath","Naveen","Ramu","nageendhra","babu","Teja","manjith","yaseen","sai","Raju", "Ramu","Teja","nazeer");
		
		        list.stream()
		         .filter(x->x.length()==7)
		         .map(x->x.concat(x))
		         .distinct()
		         .sorted()
		         .limit(4)
		         .skip(2)
		         .forEach(x-> System.out.println(x));
		        
		        System.out.println("=============== collect==============");
				 
				List<String> filterList=list.stream().filter(x->x.length()==5).collect(Collectors.toList());
				 System.out.println(filterList);
				 
				 System.out.println("============= count================");
					long count=list.stream().count();
					System.out.println(count);
		        
		        
		        System.out.println("============= find operations ================");
		        
		        Optional<String>findany=list.stream().findAny();
		   	 
		   	 System.out.println(findany.get());
		   	 
		   	 
		   	 Optional<String>findfirst=list.stream().findFirst();
		   	 
		   	 System.out.println(findfirst.get());
		   	 
		   	 
		   	 System.out.println("========== match operations================");
		        
		   	boolean anymatch=list.stream().anyMatch(x->x.length()==4);
			 System.out.println(anymatch);
		        
			 
			 boolean allmatch=list.stream().allMatch(x->x.length()<15);
		        
		        System.out.println(allmatch);
		
	}

}

package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.HashMap;
import java.util.IntSummaryStatistics;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.LongSummaryStatistics;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CollectorsTest {
	
	public static void main(String[] args) {
		


		Employee ed1=new Employee( 101, "Bharath","java",10000,"guntur");
		Employee ed2=new Employee(102, "Naveen","sql",20000,"rajamandhry");
		Employee ed3=new Employee( 103, "babu","aws",40000,"chennai");
		Employee ed4=new Employee( 104, "manjith","java",30000,"bng");
		Employee ed5=new Employee( 105, "yaseen","sql",50000,"hyd");
		Employee ed6=new Employee( 106, "Nageendhra","oracle",30000 ,"hyd");
		Employee ed7=new Employee(107, "sai","aws",60000,"bng");
		Employee ed8=new Employee(108, "raju","oracle",20000,"vijayawada");
		Employee ed9=new Employee( 109, "nazeer","java",10000,"hyd");
		
		List<Employee> list=Arrays.asList(ed1,ed2,ed3,ed4,ed5,ed6,ed7,ed8,ed9);
		
	//--------------------------------toMap()---------------------
		List<Employee> javaEmpslist=list.stream().filter(x->x.getDept().equalsIgnoreCase("java"))
				                                  .collect(Collectors.toList());
		
		System.out.println(javaEmpslist);   
		
	//---------------------------------toSet()----------------------------
		
		Set<String> depts=list.stream()
		             // .map(x->x.getDept())
				    .map(Employee::getDept)
		                 .distinct()
		             .collect(Collectors.toSet());
		System.out.println(depts);
		
	//------------------------ tomap-------------------------------
		
		Map<Integer, String> map=list.stream()
				//.collect(Collectors.toMap(x->x.getId(), x->x.getName()));
		     .collect(Collectors.toMap(Employee::getId, Employee::getName));
		System.out.println(map);
		
		Map<Integer, Employee> empmap=list.stream()
				.collect(Collectors.toMap(Employee::getId,Function.identity()));
		
		System.out.println(empmap);
		
	//----------------------------toCollection()------------------------------------
		
		LinkedList<Employee> linkedlist=list.stream()
				//.collect(Collectors.toCollection(()-> new LinkedList<Employee>()));
		         .collect(Collectors.toCollection(LinkedList::new));
		
		System.out.println(linkedlist);
		
	//-------------------------------tojoining()-----------------------
		
		String name=list.stream()
				.map(Employee::getName).collect(Collectors.joining(" "));
		
		System.out.println(name);
		
		
		
	//------------------------------------ counting()--------------------------
		
		Long count=list.stream().filter(x->x.getDept().equalsIgnoreCase("java"))
	                 .collect(Collectors.counting());
	
		    System.out.println(count);
		    
     //-------------------------------collectingAndThen()--------------------
		    
	 LinkedHashMap<Integer, Employee> linkedhashmap=list.stream()
		                              .collect(Collectors.collectingAndThen
		    		                (Collectors.toMap(Employee::getId,Function.identity()),LinkedHashMap::new));
		    
	 System.out.println(linkedhashmap);
	 
	//-------------------------------maxBy & minBy ----------------------------
		    
		    Optional<Integer> max=list.stream()
		                 .map(Employee::getSalary)
		                 .collect(Collectors.maxBy(Comparator.naturalOrder()));
		    
		    System.out.println(max);
		    
		    Optional<Integer> min=list.stream()
	                 .map(Employee::getSalary)
	                 .collect(Collectors.minBy(Comparator.naturalOrder()));
	    
		    System.out.println(min);
     //----------------------------- summingInt,summingLong,summingDouble--------------------------
		    
		    Double sum=list.stream()
		    .map(Employee::getSalary)
		    .collect(Collectors.summingDouble(x->x));
		    
		    System.out.println(sum);
	
	//--------------------------------- averagingInt,averagingLong,averagingDouble-------------------	    
		    
		    Double avg=list.stream().map(Employee:: getSalary)
		                 .collect(Collectors.averagingDouble(x->x));
		    
		    System.out.println(avg);
		    
		    Double avg1=list.stream().map(Employee:: getSalary)
	                 .collect(Collectors.averagingInt(x->x));
		    
		    System.out.println(avg1);
		    
		    
		    Double avg2=list.stream().map(Employee:: getSalary)
	                 .collect(Collectors.averagingLong(x->x));
		    
		    System.out.println(avg2);
		    
    //---------------------------------- summerizing-----------------------------
		    
		    DoubleSummaryStatistics dss=list.stream()
		    .map(Employee::getSalary).collect(Collectors.summarizingDouble(x->x));
		    
		    
		    LongSummaryStatistics dss1=list.stream()
				    .map(Employee::getSalary).collect(Collectors.summarizingLong(x->x));
				    
		    System.out.println(dss1);
		    
		    IntSummaryStatistics dss2=list.stream()
				    .map(Employee::getSalary).collect(Collectors.summarizingInt(x->x));
				    
		    System.out.println(dss2);
		    
		    System.out.println("min::"+dss.getMin());
		    System.out.println("max::"+dss.getMax());
		    System.out.println("avg::"+dss.getAverage());
		    System.out.println("sum::"+dss.getSum());
		    System.out.println("count::"+dss.getCount());
		    
		    
		    //------------------------------ groupingBy ------------------------------
		    
		    Map<String, List<Employee>> deptmap=list.stream()
		    		                      .collect(Collectors.groupingBy(Employee::getDept));
		      
		       System.out.println(deptmap);
		       
		  Map<String, Long> deptcounts=list.stream()
	                      .collect(Collectors.groupingBy(Employee::getDept,Collectors.counting()));
		       
		  System.out.println(deptcounts);
		       
		    
		 //-----------------------------------partitioning by   
		    
		  Map<Boolean, List<Employee>> partitionby=list.stream()
		                                  .collect(Collectors.partitioningBy(x->x.getSalary()>10000));
		  
		  System.out.println(partitionby);
		   
	Map<String, Double> deptAvg=list.stream()
		.collect(Collectors.groupingBy(Employee::getDept,Collectors.averagingDouble(Employee::getSalary)));
		  System.out.println(deptAvg);
		  
	   
		  
		    map.entrySet().stream().forEach(System.out::println);
		  
		  
	}
	
	

}

package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class EmployeeTask {
	
	public static void main(String[] args) {
		
		Employee ed1=new Employee( 101, "Bharath","java",10000,"guntur");
		Employee ed2=new Employee(102, "Naveen","sql",20000,"rajamandhry");
		Employee ed3=new Employee( 103, "babu","aws",40000,"chennai");
		Employee ed4=new Employee( 104, "manjith","java",30000,"bng");
		Employee ed5=new Employee( 105, "Bharath","sql",50000,"hyd");
		Employee ed6=new Employee( 106, "Nageendhra","oracle",30000 ,"hyd");
		Employee ed7=new Employee(107, "sai","aws",60000,"bng");
		Employee ed8=new Employee(108, "Naveen","oracle",20000,"vijayawada");
		Employee ed9=new Employee( 109, "nazeer","java",10000,"hyd");
		
		
		List<Employee> list=Arrays.asList(ed1,ed2,ed3,ed4,ed5,ed6,ed7,ed8,ed9);
		
		Integer secondhigestsalary=list.stream()
				.map(x->x.getSalary()).distinct()
				.sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		
		         System.out.println(secondhigestsalary);
		         
		         
		         
		         list.stream().filter(x->x.equals(list.))
		         
		         .forEach(System.out::println);
		         
		         
	}
	
	

}

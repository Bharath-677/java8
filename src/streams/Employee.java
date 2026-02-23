package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.Collectors;

public class Employee {
	
	int id;
	String name;
	String dept;
	int salary;
	String city;
	
	
	
	
	public Employee(int id, String name, String dept, int salary, String city) {
		super();
		this.id = id;
		this.name = name;
		this.dept = dept;
		this.salary = salary;
		this.city = city;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", dept=" + dept + ", salary=" + salary + ", city=" + city+ "]";
	}




	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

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
		         list.stream()
		         .filter(x->x.dept=="java"|| x.dept=="sql")
		         .map(x->x.salary*1.5)
		         .sorted()
		         .distinct()
		         .limit(3)
		         .skip(1)
		         .forEach(x->System.out.println(x));
		              
		         
		         System.out.println("=============== collect==============");
		         
		        List<Double> esalary= list.stream().filter(x->x.dept=="java").map(x->x.salary*1.5).collect(Collectors.toList());
		         System.out.println(esalary);
				 
		         System.out.println("============= min ================");
				 
				 OptionalInt min=list.stream().mapToInt(x->x.salary).min();
				 
				 System.out.println("MIN::"+min.getAsInt());
				 
				 
				OptionalInt max= list.stream().mapToInt(x->x.salary).max();
				
				System.out.println("max::"+max.getAsInt());
				
				
				System.out.println("============== count ================");
				
				long count=list.stream().count();
				
				System.out.println("count::"+count);
				
				long sum=list.stream().mapToInt(x->x.salary).sum();
				System.out.println("sum::"+sum);
				
				
				System.out.println("============= match operations================");
				 
				 boolean anymatch=list.stream().anyMatch(x->x.salary>10000);
				 System.out.println(anymatch);
				 
				boolean allmatch=list.stream().allMatch(x->x.salary<70000);
				System.out.println(allmatch);
				
				
				System.out.println("================ find=========================");
				
				 Optional<Employee> findany=list.stream().findAny();
				 
				 System.out.println(findany.get());
				 
				 Optional<Employee> findfirst=list.stream().findFirst();
				 System.out.println(findfirst.get()); 
				
				 
				 
				   System.out.println("============================");
				
		       int secondhighestsalary =list.stream().map(x->x.salary).distinct()
		         .sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		         
		         System.out.println("second highest salary::"+secondhighestsalary);
		         
		         
		        long deptcount= list.stream().map(x->x.dept).distinct().count();
		         System.out.println("Dept count::"+deptcount);
		         
	}

}

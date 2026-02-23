package features;

public class Employee implements HR,TeamLead {

	//dimond problem -- backward compatibility
	
	@Override
	public String company() {
		
		return "Infosys";
	}

     @Override
	public String role() {
		
		//return HR.super.role();
		
		return TeamLead.super.role();
	}

	 public static void main(String[] args) {
		
		Employee e1=new Employee();
		
		System.out.println(e1.company());
		System.out.println(e1.role());
	   TeamLead.location();
	   e1.Branch();
	   
	}
	
	
	
	

}

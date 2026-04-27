package salaries;

public class PermanentEmployee extends Employee {

	double salary; 
	
	public PermanentEmployee(String name, double baseSalary) {
		super(name, baseSalary);
		salary = baseSalary;
	}

	@Override
	public double calculateSalary() {
		
		return salary;
	}

}

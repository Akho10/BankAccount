package salaries;
//import java.util.*;

public class ContractEmployee extends Employee{

	double salary; 
	double monthsWorked;
	
	
	
	public ContractEmployee(String name, double baseSalary, double monthsWorked) {
		super(name, baseSalary);
		this.monthsWorked = monthsWorked;
		salary = baseSalary * monthsWorked /12;
	}

	@Override
	public double calculateSalary() {

		return salary;
		
	}
	

}

package salaries;
import java.util.*;

public class Main {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter your name: ");
		String name = scanner.nextLine();
		System.out.println("What type of employee are you");
		System.out.println("1. Permanent Employee");
		System.out.println("2. Contract Employee");
		int empType = scanner.nextInt();
		
		if(empType == 1) {
			Employee emp = new PermanentEmployee("", 45753.75);
			System.out.printf("%s your salary is R%.2f",name,emp.calculateSalary());
			
		}else if(empType == 2) {
			
			System.out.println("How many months have you worked? ");
			double monthsWorked = scanner.nextDouble();
			
            Employee emp = new ContractEmployee("", 29421.70,monthsWorked);
			System.out.printf("%s your salary is R%.2f",name,emp.calculateSalary());
		}else {
			System.out.println("Please choose valid type.");
		}
		
		scanner.close();
		
	}
}

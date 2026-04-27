package payment;
import java.util.*;

public class Main {

	public static void main(String[] args) {
		
		try{
			Scanner scanner = new Scanner(System.in);
			System.out.println("Enter your amount: ");
			int amount = scanner.nextInt();
			
			System.out.println("Choose payment type : ");
			System.out.println("1. Cash payment");
			System.out.println("2. Card payment");
			int option = scanner.nextInt();
			
			
			if(option == 1) {
				
				PaymentMethod method1 = new CashPayment();
				method1.pay(amount);
				method1.getReceipt();
				
				//System.out.printf("Your payment of %f was successful", method1);
				
				
				
			}else if (option == 2) {
				
				PaymentMethod method2 = new CardPayment();
				method2.pay(amount);
				method2.getReceipt();
				//System.out.printf("Your payment of %f was successful", method2);
				
			}else {
				System.out.println("Invalid payment choice. Please choose between 1/2.");
			}
			scanner.close();
		}catch(Exception e) {
			System.out.println("Invalid. Please try enter amount again.");
		}
		
		
		
		

		
	}
}

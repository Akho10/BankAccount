package payment;
import java.util.*;


public class CardPayment implements PaymentMethod {
	
	int storedPin = 1234;
	double cardAmount;
	int inputPin;
	


	@Override
	public boolean pay(double amount) {
		
		try {
			Scanner scanner = new Scanner(System.in);
			System.out.println("Enter you 4-digit pin: ");
			inputPin = scanner.nextInt();
			
			if(inputPin == storedPin) {
				
				System.out.println("Pin is correct. You have successfully paid using a card\n");
				cardAmount = amount;
			
				scanner.close();
				
				
			}
			else {
				System.out.println("Incorrect pin");
				scanner.close();
				
				
			}
		}catch(Exception e) {
			System.out.println("Please enter a valid 4-digit pin.\n");
		
		}
		
		 return true;
		
	}


	@Override
	public String getReceipt() {
		
		System.out.println("..........Your card payment receipt...........\n");
		
		if(inputPin == storedPin) {
			
			
			System.out.println("Your payment of " + cardAmount + " is successful");
			
			//System.out.printf("You have made a card payment of %f " ,amount);
			
		}else {
			System.out.println("Your payment was unsuccessful");
		}
		return null;
		
	}

	
}

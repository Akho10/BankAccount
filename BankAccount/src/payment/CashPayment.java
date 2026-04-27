package payment;
//import java.util.*;

public class CashPayment implements PaymentMethod{
	
	double cashAmount;


	@Override
	public boolean pay(double amount) {
		cashAmount = amount;
//		Scanner scanner = new Scanner(System.in);
//		System.out.println("Enter amount to pay: ");
//		amount = scanner.nextDouble();
		System.out.println("You have successfully paid using cash.\n");
	
//		scanner.close();
		return true;
	}
	
	@Override
	public String getReceipt() {
		System.out.println("..........Your cash payment receipt...........\n");
		System.out.println("Your payment of " + cashAmount + " is successful");
		return null;
	}

	
}

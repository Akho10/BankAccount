package payment;

public interface PaymentMethod {

	
	public boolean pay(double amount);
	
	public String getReceipt();
	
	
	
}

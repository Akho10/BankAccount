
import java.util.*;

public class BankAccount {
	
	public static void main(String[] args) {
		
		
	    
	    String accountHolder;
	    double balance;
	    
	    Scanner scanner = new Scanner(System.in);
	  try{
		  System.out.println("-----------WELCOME TO YOUR BANK ACCOUNT---------\n");
		    System.out.print("Please enter your name: ");
		    accountHolder = scanner.nextLine();
		    
		    System.out.print("Please enter your starting balance: ");
		    balance = scanner.nextDouble();
		    
		    int option;
		    System.out.println("Hi " + accountHolder + " please choose an option below: \n");
		    System.out.println("1. Deposit");
		    System.out.println("2. Withdraw");
		    System.out.println("3. Display my balance");
		    System.out.println("4. Exit\n");
		    option = scanner.nextInt();
		    
		    switch(option) {
		    case 1: {
		    	System.out.print("Enter your deposit amount: \n");
		    	double depositAmount =  scanner.nextDouble();
		    	System.out.println(accountHolder + " your new balance is " + (depositAmount + balance) );
		    	break;
		    }
		    case 2: {
		    	System.out.print("Enter amount to withdraw: ");
		    	double withdrawal = scanner.nextDouble();
		    	
		    	if(withdrawal <= balance) {
			         
		        	System.out.println("You have successfully withdrawn " + withdrawal);
		        	System.out.println("Your remaining balance is " + (balance - withdrawal));
		        }else {
		        	System.out.println("You have an insuffiecient balance to deposit. Your available balance is " + balance);
		        	
		        }
		    	break;
		    	
		    }
		    case 3: {
		    	System.out.println("Your balance is " + balance);
		    	break;
		    	
		    }
		    case 4:{
		    	System.out.println("....Goodbye... ");
		    	break;
		    	
		    }
		    default: {
		    	
		    	System.out.println("Error. Please enter a valid opiton.");
		    	
		    }
		    
	    	
		    
		    }
		    
	  }catch(Exception e) {
		  System.out.println("Invalid " + e.getMessage());
	  }
	    
	    
	    scanner.close();
	
	    
	   

//	    public BankAccount(String accountHolder, double balance)
//	    {
//	        this.accountHolder = accountHolder;
//	        this.balance = balance;
//	    }
//
//	      public String getAccountHolder(){
//	        return accountHolder;
//	    }
//
//	    public void setAccountHolder(String accountHolder){
//	        this.accountHolder = accountHolder;
//	    }
//
//	     public String getBalance(){
//	        return accountHolder;
//	    }
//
//	    public void setBalance(double balance){
//	         this.balance = balance;
//	    }
//
//	    //method to to deposit amount
//	    public double depositMoney(double newBalance){
//
//	        double newBalance = balance + deposit;
//
//	        return;
//	    }
//	
//	    //method to withdraw amount only if balance is enough
//	    public double withdrawMoney(double withdrawal){
//
//	        if(withdrawal <= balance) {
//	         
//	        	System.out.println("You have successfully withdrawn " + withdrawal);
//	        }else {
//	        	System.out.println("You have an insuffiecient balance");
//	        }
//
//	        return;
//	    }
//	
//	    //method to display balance
//         
//	    public double showBalance(double balance){
//
//	       return balance.show();
//	        
//	    }
//	    


	}


}

package practicle.com;

public class ATM {

	private int pin;
	private double balance;
	
	ATM(int pin, double balance) {
		this.pin = pin;
		this.balance = balance;
	}
	
	public boolean checkPin(int interpin) {
	  return pin == interpin;	
	}
	
	public void checkBalance() {
		System.out.println("balance ----> " + balance);
		
	}
	
	public void withdrawMoney(double amount) {
		
		if(amount <= 0) { 
			System.out.println("invalid amount ");
		} else if(balance < amount) {
			System.out.println("Insufficient balance");
			
		} else {
			balance = balance - amount;

            System.out.println("Withdrawal successful.");
            System.out.println("Remaining Balance: Rs. " + balance);
		}
	}
		
		public void depositMoney(double amount) {
			
			if(amount <= 0) { 
				System.out.println("invalid amount ");
			}else {
				balance = balance + amount;

	            System.out.println("deposite successful.");
	            System.out.println("Remaining Balance: Rs. " + balance);
			}
	}
}

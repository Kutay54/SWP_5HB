package innereKlassen;

public class Bank {

	private double balance;
	


	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	
	
	public void showBalance() {
		System.out.println(balance);
	}
	
	
	public class Account {
		public void deposit(double amount) {
			Bank.this.balance =+ amount;
		}
	}
	
	public static void main(String[] args) {
		Bank b = new Bank();
		Account a = b.new Account();
		a.deposit(1000);
		b.showBalance();
		a.deposit(500);
		b.showBalance();
	}

}

package encapsulation;

public class BankAccount {
	private double balance;

	public BankAccount(double intialbalance) {
		super();
		this.balance = intialbalance;
	}

	public void deposit(int deposit_amount) {
		if (deposit_amount > 0) {
			balance += deposit_amount;
			System.out.println("Deposited "+deposit_amount);
		}
	}

	public void withdraw(double withdrawAmount) {
		if (withdrawAmount > 0 && withdrawAmount <= balance) {
			balance -= withdrawAmount;
			System.out.println("Withdrawn " + withdrawAmount);
		} else {
			System.out.println("Insufficient Balance");
		}
	}

	public double getBalance() {
		return balance;
	}

}

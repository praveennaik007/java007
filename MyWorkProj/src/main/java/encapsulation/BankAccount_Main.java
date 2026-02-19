package encapsulation;

public class BankAccount_Main {
	public static void main(String[] args) {
		BankAccount bank = new BankAccount(5000);
		System.out.println(bank.getBalance());// 5000.0
		bank.deposit(2000);// Deposited 2000
		System.out.println(bank.getBalance());// 7000.0
		bank.withdraw(1000);// Withdrawn 1000.0
		System.out.println(bank.getBalance());// 6000.0

	}
}

class Bank {
	private double balance;

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
}

class MainBank {
	public static void main(String[] args) {
		Bank bank = new Bank();

		bank.setBalance(100000);

		System.out.println(bank.getBalance());
	}
}
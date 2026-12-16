package entities;

public class SavingsAccount extends Account {
	private Double interestRate;

	public SavingsAccount(Integer number, String holder, Double balance, Double interestRate) {
		super(number, holder, balance);
		this.interestRate = interestRate;
	}
	
	public void updateBalance() {
		balance += interestRate*balance;
	}
	
	@Override
	public void withdraw(Double amount) {
		balance -=amount;
	}
}

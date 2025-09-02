package bankingservices;


public class CheckBalance {
	private static double balance=17280.64;
	
	public static double getBalance() {
		return balance;
	}
	public static void setBalance(double balance) {
		CheckBalance.balance = balance;
	}
	public static void checkBalance() {
		System.out.println("Total amount is: "+getBalance());
	}
	public static void depositMoney(int amount) {
		balance+=amount;
		System.out.println("Amount debited to your bank is: "+amount);
		System.out.println("Total balance is: "+balance);
	}
	public static void withdrawMoney(int amount) {
		if(balance>=amount) {
			balance-=amount;
			System.out.println("Amount withdraw to your bank is: "+amount);
			System.out.println("Total balance is: "+balance);
		}
		else {
			System.out.println("Please enter valid amount your balance is: "+getBalance());
			Withdraw.withdraw();
		}
	}
}

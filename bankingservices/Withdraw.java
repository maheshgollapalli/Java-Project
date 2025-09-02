package bankingservices;

import java.util.Scanner;

public class Withdraw {
	static Scanner sc=new Scanner(System.in);
	private static int amount;
	
	public static int getAmount() {
		return amount;
	}

	public static void setAmount(int amount) {
		Withdraw.amount = amount;
	}

	public static void withdraw() {
		System.out.println("Enter amount to Withdraw: ");
		Withdraw.setAmount(sc.nextInt());
		CheckBalance.withdrawMoney(amount);
	}
}

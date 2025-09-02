package bankingservices;

import java.util.Scanner;

public class Deposit {
	static Scanner sc=new Scanner(System.in);
	private static int amount;
	
	public static int getAmount() {
		return amount;
	}

	public static void setAmount(int amount) {
		Deposit.amount = amount;
	}

	public static void deposit() {
		System.out.println("Enter amount to Deposit: ");
		Deposit.setAmount(sc.nextInt());
		CheckBalance.depositMoney(getAmount());
	}
	
}

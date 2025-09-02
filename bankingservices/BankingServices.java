package bankingservices;

import java.util.Scanner;
import mainclass.*;

public class BankingServices {
	static Scanner sc=new Scanner(System.in);
	public static void menu() {
		System.out.println("Banking Services...");
	}
	public static void services() {
		int choice;
		System.out.println("Enter the number between 1-6 for required services: ");
		System.out.println("1.Check Balance");
		System.out.println("2.Deposit Money");
		System.out.println("3.Withdraw Money");
		System.out.println("4.Apply for ATM");
		System.out.println("5.Apply for Checkbook");
		System.out.println("6.Exit");
		choice=sc.nextInt();
		switch(choice) {
			case 1:{
				CheckBalance.checkBalance();
				break;
			}
			case 2:{
				Deposit.deposit();
				break;
			}
			case 3:{
				Withdraw.withdraw();
				break;
			}
			case 4:{
				ATMApplication.applyATM();
				break;
			}
			case 5:{
				CheckBook.applyCheckBook();
				break;
			}
			case 6:{
				Main.welcome();
				break;
			}
			default:{
				System.out.println("Enter valid number 1-6 ");
				services();
			}
		}
	}
}

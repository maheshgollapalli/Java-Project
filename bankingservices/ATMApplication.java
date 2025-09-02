package bankingservices;

import java.util.Scanner;
import home.*;

public class ATMApplication{
	static Scanner sc=new Scanner(System.in);
	private static long mobileNumber;
	
	public static long getMobileNumber() {
		return mobileNumber;
	}
	public static void setMobileNumber(long mobileNumber) {
		ATMApplication.mobileNumber = mobileNumber;
	}
	
	public static void applyATM() {
		while(true) {
			try {
				System.out.println("Enter your linked Phone Number to Bank Account :");
				ATMApplication.setMobileNumber(sc.nextLong());
				checkingNumber();
				break;
			}
			catch(Exception e) {
				System.out.println(e.getMessage());
			}
		}
		
	}
	public static void checkingNumber() throws Exception {
		if(!(getMobileNumber()==Home.atm())) {
			throw new Exception("Invalid Number and try again");
		}
		else {
			System.out.println("Successfully applied for ATM card and it will receive through the post.");
		}
	}
}

package home;
import unimplementedmethods.*;
import mainclass.*;
import java.util.Scanner;
import bankingservices.*;
public class Home implements UnImplementedMethods{
	Scanner sc=new Scanner(System.in);
	private static long accountNumber;
    private static long mobileNumber;
    private static String holderName;
	public static long getAccountNumber() {
		return accountNumber;
	}
	public static void setAccountNumber(long accountNumber) {
		Home.accountNumber = accountNumber;
	}
	public static long getMobileNumber() {
		return mobileNumber;
	}
	public static void setMobileNumber(long mobileNumber) {
		Home.mobileNumber = mobileNumber;
	}
	public static String getHolderName() {
		return holderName;
	}
	public static void setHolderName(String holderName) {
		Home.holderName = holderName;
	}
    

	public void home() {
		while(true) {
			try {
				System.out.println("Enter your Bank Account Number: ");
				Home.setAccountNumber(sc.nextLong());
				Home obj=new Home();
				obj.checkAccountNumber();
				break;
			}
			catch(Exception e1) {
				System.out.println(e1.getMessage());
				System.out.println("Re-enter and try again.");
			}
		}
		System.out.println("Enter Account Holder name:");
		holderName=sc.next();
		while(true) {
			try {
				System.out.println("Enter your Mobile Number: ");
				Home.setMobileNumber(sc.nextLong());
				Home obj=new Home();
				obj.checkMobileNumber();
				break;
			}
			catch(Exception e2) {
				System.out.println(e2.getMessage());
				System.out.println("Re-enter and try again.");
			}
		}
		System.out.println("Hii Mr."+holderName+" you have registered with your mobile number : "+getMobileNumber());
		System.out.println("Your Account number is: "+getAccountNumber());
		BankingServices.menu();
		BankingServices.services();
	}
	
	public void checkAccountNumber() throws Exception {
		int count=0;
		int accountNumLength=12;
		long num=getAccountNumber();
		while(num>0) {
			count++;
			num/=10;
		}
		if(count!=accountNumLength){
				throw new Exception("AccountNumber must be 12 digits");
		}
	}
	public void checkMobileNumber() throws Exception{
		int count=0;
		int mobileNumLength=10;
		long num=getMobileNumber();
		while(num>0) {
			count++;
			num/=10;
		}
		if(count!=mobileNumLength){
				throw new Exception("MobileNumber must be 10 digits");
		}
	}
	public static long atm() {
		return getMobileNumber();
	}
}

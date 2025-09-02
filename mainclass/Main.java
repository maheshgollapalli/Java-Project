package mainclass;
import java.sql.*;
import bankingservices.*;
import home.*;
public class Main {
	public static void welcome() {
		System.out.println("Welcome to our Bank...");
	}
	public static void main(String[] args) throws Exception{
		Home oob = new  Home();
		oob.home();
		String url="jdbc:mysql://localhost:3306/mahesh";
		String name="mahesh";
		String pass="9933";
		String query = "INSERT INTO bankingapplication (AccountNumber, AccountHolderName, PhoneNumber, Deposit, Withdraw, TotalAmount) VALUES (?, ?, ?, ?, ?, ?)";

		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection(url,name,pass);
		PreparedStatement ps = con.prepareStatement(query);
		ps.setLong(1, Home.getAccountNumber());        
		ps.setString(2, Home.getHolderName()); 
		ps.setLong(3, Home.getMobileNumber());
		ps.setInt(4,Deposit.getAmount());        
		ps.setInt(5,Withdraw.getAmount()); 
		ps.setDouble(6,CheckBalance.getBalance());
		ps.executeUpdate();
		
		ps.close();
		con.close();
	}
}

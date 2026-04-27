//Task 1. Bank Account Management system
package statickeyword;
class BankAccount
{
		int accountNumber;
		String holderName;
		double balance;
		static String bankName = "SmartBank";
		static double interestRate = 5.5;
		static int totalAccounts = 0;
		
		BankAccount(int accountNumber,String holderName,double balance)
		{
			this.accountNumber=accountNumber;
			this.holderName=holderName;
			this.balance=balance;
			
			totalAccounts++;
		}
		
		 void displayAccount() {
		        System.out.println("***** Account Details *****");
		        System.out.println("Account Number: " + accountNumber);
		        System.out.println("Holder Name: " + holderName);
		        System.out.println("Balance: " + balance);
		        System.out.println("Bank Name: " + bankName);
		        double inter=(balance*interestRate)/100;
		        System.out.println("Interest Rate: " + inter);
		        System.out.println();
		    }
		 static void showBankDetails()
		 {
		        System.out.println("***** Bank Details *****");
		        System.out.println("Bank Name: " + bankName);
		        System.out.println("Interest Rate: " + interestRate);
		        System.out.println("Total Accounts: " + totalAccounts);
		    }
}
public class Bank 
{
	public static void main(String[] args) 
	{
		BankAccount obj = new BankAccount(1234567890,"nutan",25000);
		obj.displayAccount();
		
		BankAccount obj1 = new BankAccount(1234567891,"pooja",35000);
		obj1.displayAccount();
		
		BankAccount obj2 = new BankAccount(1234567892,"riya",40000);
		obj2.displayAccount();
		
		BankAccount.showBankDetails();
		
	}
}

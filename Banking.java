import java.util.*;

class Accounting{
	double balance;
	String name;
	List<String> transactionHistory;

	public Accounting(double initialBalance, String name){
		this.balance = initialBalance;
		this.name = name;
		this.transactionHistory = new ArrayList<>();
		transactionHistory.add("Account Holder Name: "+name+" Initial Balance: "+initialBalance);
	}
	public void deposit(double amount){
		if(amount >0){
			balance +=amount;
			transactionHistory.add("Amount Deposited: "+amount+" Total Balance: "+balance);
			System.out.println("Amount Deposited Successfully");
		}else{
			System.out.println("Invalid Amount");
		}
	}
	public void withdraw(double amount){
		if(amount >0 || amount <= balance){
		balance -=amount;
		transactionHistory.add("Amount Withdrawal: "+amount+" Total Balance: "+balance);
		System.out.println("Withdraw Successfully");
		}else{
			System.out.println("Invalid Amount");
		}
	}
	public void printBalance(){
		System.out.println("Your Current Balance: "+balance);
	}
	public void printTransactionHistory(){
		System.out.println("Transaction History");
		for(String history:transactionHistory){
			System.out.println(history);
		}
	}
}
public class Banking{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Account Holder Name: ");
		String name = sc.nextLine();
		System.out.println("Enter Initial Amount: ");
		double amount = sc.nextDouble();

		Accounting account = new Accounting(amount, name);
		while (true) {
			System.out.println("Select Your Choice");
			System.out.println("1.Add Amount");
			System.out.println("2.Withdraw Amount");
			System.out.println("3.Check Balance");
			System.out.println("4.Transaction History");
			System.out.println("5.Exit");
			int choice = sc.nextInt();

			switch (choice) {
				case 1:
					System.out.print("Enter Deposit Amount: ");
					double money = sc.nextDouble();
					account.deposit(money);
					break;
				case 2:
					System.out.print("Enter Amount to Withdraw: ");
					double withdrawAmount = sc.nextDouble(); 
					account.withdraw(withdrawAmount);
					break;
				case 3:
					account.printBalance();
					break;
				case 4:
					account.printTransactionHistory();
					break;
				case 5:
					System.out.println("Exiting...");
					sc.close();
					System.exit(0);
				default:
					System.out.println("Invalid Choice");
					break;
			}
		}

	}
}
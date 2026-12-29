//	encapulation ---> wrapping the data like variables, methods
// in a single unit and restrict  the direct access the data

package classandobject;
class BankAccount {
private double balance;
public double getBalance(){   //get -->return 
	return balance;
}
public void deposit(double amount) {
	if(amount>0) {
		balance=balance+amount;
		System.out.println("Amount Deposited");
	}else {
		System.out.println("Amount Deposited");
	}
}
public void withdraw(double amount) {
	if(amount>0 && amount <=balance) {
		balance=balance-amount;
		System.out.println("Withdraw successful");
	}else {
		System.out.println("Insufficient Balance");
	}
}
}
public class encapulation {
	public static void main(String[] args) {
	BankAccount b=new BankAccount();
	b.deposit(10000);
	b.withdraw(2000);
	System.out.println(b.getBalance());
	}

}

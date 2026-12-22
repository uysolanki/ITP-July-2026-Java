package day10;

public class Bank {
	
	private double balance;
	
	public Bank() {}
	
	public Bank(double balance)
	{
		this.balance=balance;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public synchronized void withdraw(double withdrawAmt, String sonName) throws InterruptedException
	{
		if(withdrawAmt>balance)
		{
			System.out.println("Insufficient Funds");
			System.out.println(sonName + " Waiting...");
			wait();
		}
		this.balance-=withdrawAmt;
		
		System.out.println("Withdrwal successful for "+sonName);
		System.out.println("Account Balance : " + balance);
	}
	
	
	public synchronized void deposit(double depositAmt)
	{
		this.balance+=depositAmt;
		notifyAll();
	}

}

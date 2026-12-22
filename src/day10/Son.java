package day10;

public class Son extends Thread {

	private Bank bank;
	private double salary;
	private String sonName;
	
	public Son(Bank bank)
	{
		this.bank=bank;
	}
	
	public Son(Bank bank,double salary, String sonName)
	{
		this.bank=bank;
		this.salary=salary;
		this.sonName=sonName;
	}
	
	@Override
	public void run() {
		try {
			bank.withdraw(salary,sonName);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}

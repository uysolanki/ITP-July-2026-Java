package day10;

public class Father extends Thread {

	private Bank bank;
	public Father(Bank bank)
	{
		this.bank=bank;
	}
	
	@Override
	public void run() {
		
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		bank.deposit(20000);
	}

}

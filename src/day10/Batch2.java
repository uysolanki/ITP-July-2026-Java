package day10;

public class Batch2  implements Runnable{
	
	@Override
	public void run() {

		for(int i=1001;i<=2000;i++)
		{
			System.out.println("\t\t"+i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

}

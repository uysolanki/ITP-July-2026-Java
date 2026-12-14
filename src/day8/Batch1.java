package day8;

public class Batch1  implements Runnable{
	
	@Override
	public void run() {

		for(int i=1;i<=1000;i++)
			System.out.println(i);
	}

}

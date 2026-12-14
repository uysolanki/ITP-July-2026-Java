package day8;

public class Batch2  implements Runnable{
	
	@Override
	public void run() {

		for(int i=1001;i<=2000;i++)
			System.out.println("\t\t"+i);
	}

}

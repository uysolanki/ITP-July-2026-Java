package day12;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolDemo {

	public static void main(String[] args) {
		ExecutorService executor = Executors.newFixedThreadPool(4);

        // Submit tasks instead of starting threads
        executor.submit(new Thread(()->{
			for(int i=5000;i<=6000;i++)
				System.out.println(i);
		}));
        executor.submit(new Thread(()->{
			for(int i=8000;i<=9000;i++)
				System.out.println("\t\t"+i);
		}));
        

        executor.shutdown(); 
        

	}

}

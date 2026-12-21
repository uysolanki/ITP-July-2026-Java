package day12;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
public class Receiver {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		String filename="myfolder/file3.dat";
		
		FileInputStream fis=new FileInputStream(filename);
		ObjectInputStream ois=new ObjectInputStream(fis);
		
		Employee e1=(Employee)ois.readObject(); //777    
		
		
		ois.close();
		fis.close();
		
		System.out.println(e1);
		
	}
}

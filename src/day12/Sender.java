package day12;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Sender {

	public static void main(String[] args) throws IOException {
		String filename="myfolder/file3.dat";
		
		FileOutputStream fos=new FileOutputStream(filename);
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		
		Employee e1=new Employee(45,"Rohit",800.0);
		oos.writeObject(e1);
		
		oos.close();
		fos.close();
		
		System.out.println("Data written to file");
		
	}
}
//long serialVersionUID = 777
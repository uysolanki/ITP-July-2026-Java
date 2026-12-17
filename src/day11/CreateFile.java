package day11;

import java.io.FileWriter;
import java.io.IOException;

public class CreateFile {
public static void main(String[] args) throws IOException {
	
	String filename="myfolder/file1.txt";
	FileWriter fw=new FileWriter(filename,true);
	fw.append("\n2027 Winners : ITPM Java July");
	
	fw.close();
	
	System.out.println("Data Written to File");
}
}

//Welcome to ITP Premier League
//2027 Winners : ITPM Java July
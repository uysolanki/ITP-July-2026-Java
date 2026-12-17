package day11;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadFileMultipleLine {
public static void main(String[] args) throws IOException  {
	
	String filename="myfolder/file2.txt";
	FileReader fr=new FileReader(filename);
	
	BufferedReader br=new BufferedReader(fr);  //console
	String data=null;
	while( (data=br.readLine())!=null)
	System.out.println(data);
	
	
}
}

//Welcome to ITP Premier League
//2027 Winners : ITPM Java July
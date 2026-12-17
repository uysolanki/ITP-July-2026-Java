package day11;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileSearch {
public static void main(String[] args) throws IOException  {
	
	String filename="myfolder/file1.txt";
	String text="ITP";
	int counter=0;
	int startIndex=0;
	
	
	FileReader fr=new FileReader(filename);
	
	BufferedReader br=new BufferedReader(fr);  //console
	
	String data=br.readLine();
	int index=0;
	do
	{
		index=data.indexOf(text,startIndex);			//index=24   //index=-1
		if(index!=-1)
		{
			counter++;
			startIndex=index+text.length();			  	
		}
	}while(index!=-1);
	
	System.out.println(counter);

}
}


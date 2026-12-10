package day6;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import day5.Employee;

public class groupingByDemo {

	public static void main(String[] args) {

		List<String> months=Arrays.asList("January","February","March","April","May","June","July","August","September","October","November","December");       //A
		
		Map<Character,List<String>> hashmap=months.stream()
				.collect(Collectors.groupingBy(m->m.charAt(0)));
		
		System.out.println(hashmap);
		
		//how many months start with the respective char
		Map<Character,Long> hashmap1=months.stream()
				.collect(Collectors.groupingBy(m->m.charAt(0),Collectors.counting()));
		
		System.out.println(hashmap1);
		
		//which char has the maximum number of months starting with
		
		char max=hashmap1.entrySet().stream()   //Entry   ->   
		.max(Map.Entry.comparingByValue())       //J=3          J
		.map(Map.Entry::getKey)
		.get();
		
		System.out.println(max);
		
		
		//count of dept wise
		//IT=3
		//Sales=4
		
		
		//dept name with the max emps
		
		
		//count of yoj wise
		//2010=3
		//2102=4
				
				
		//year with the max emps joined   ->2015
	} 

}
//{
//A=["April","August"]
//F=["February]
//J=["January","June","July"]
//M=[
//}


//{
//A=2
//F=1
//J=3
//M=2
//N=1
//O=1
//D=1
//S=1
//}
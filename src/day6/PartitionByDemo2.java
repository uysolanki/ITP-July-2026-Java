package day6;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitionByDemo2 {

	public static void main(String[] args) {

		List<String> months=Arrays.asList("January","February","March","April","May","June","July","August","September","October","November","December");       //A
		
		//ber  and non ber ending months
		
		Map<Boolean,List<String>> hashmap=months.stream()
				.collect(Collectors.partitioningBy(month->month.endsWith("ber")));
		
		System.out.println(hashmap);
		
		//count of months which ber  and non ber ending months
		
		Map<Boolean,Long> hashmap1=months.stream()
				.collect(Collectors.partitioningBy(month->month.endsWith("ber"),Collectors.counting()));
		
		System.out.println(hashmap1);
		
		
		Map<Boolean,String> hashmap2=months.stream()
				.collect(Collectors.partitioningBy(month->month.endsWith("ber"),Collectors.joining(", ")));
		
		System.out.println(hashmap2);
	}

}
//false="January, February, March, April, May, June, July, August"
//true="September, October, November, December"
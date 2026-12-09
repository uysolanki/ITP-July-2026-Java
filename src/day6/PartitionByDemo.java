package day6;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitionByDemo {

	public static void main(String[] args) {

		List<Integer> numbers=Arrays.asList(1,2,3,4,5,6,7);       //A
		
		Map<Boolean,List<Integer>> hashmap=numbers.stream()
		.collect(Collectors.partitioningBy(n->n%2==0));
		
		System.out.println(hashmap);
		
		//display list of only odd numbers     //[1,3,5] 
		
		//System.out.println(hashmap.get(false));
		//downstream
		Map<Boolean,Long> hashmap1=numbers.stream()
				.collect(Collectors.partitioningBy(n->n%2==0,Collectors.counting()));
		
		
		System.out.println(hashmap1);
	}

}
//true=4
//false=3

package day1;

import java.util.ArrayList;
import java.util.List;

public class GroupByLength {

	public static void main(String[] args) {
		String str="one two three four five six seven eight nine ten";
		
		List<Integer> numbers=new ArrayList<Integer>();
		
		numbers.add(10);				//0
		
		int n=numbers.get(0);
		System.out.println(n);
		
		

	}
}

/*
[one, two, six, ten]
[four, five,  nine]
[three, seven, eight]
*/

/*
[[one, two, six, ten][four, five,  nine][three, seven, eight]]
*/

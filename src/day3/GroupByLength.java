package day3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupByLength {

	public static void main(String[] args) {
		String str="one two three four five six seven eight nine ten";
		String words[]=str.split(" ");
		System.out.println(Arrays.toString(words));
		
		Map<Integer,List<String>> hashmap=new HashMap();
		
		for(String word:words)			//word="three"
		{
			int key=word.length();		//key=5
			hashmap.putIfAbsent(key, new ArrayList());
			
			hashmap.get(key).add(word);
		}
		
		System.out.println(hashmap.values());

	}
}

/*
{
3=[one,two]
5=[three]
}


target:
{
3 = [one, two, six, ten],
4 = [four, five,  nine],
5 = [three, seven, eight]
}


*/
//
/*
[one, two, six, ten]
[four, five,  nine]
[three, seven, eight]
*/

/*
[[one, two, six, ten][four, five,  nine][three, seven, eight]]
*/

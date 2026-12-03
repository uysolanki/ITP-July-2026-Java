package day2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class List2D {

	public static void main(String[] args) {
		List<String> mh=new ArrayList();
		mh.add("Mumbai");
		mh.add("Pune");
		mh.add("Nashik");
		
		System.out.println(mh);
		
		List<String> rj=new ArrayList(Arrays.asList("Jaipur","Churu","Udaipur"));
		System.out.println(rj);

		List<String> India=new ArrayList();
		India.addAll(mh);
		India.addAll(rj);
		
		System.out.println(India.size());
		
		List<String> gj=new ArrayList(Arrays.asList("Ahmedabad","Surat","Vapi"));
		
		List<List<String>> India1=new ArrayList();
		India1.add(rj);
		India1.add(mh);
		India1.add(gj);
		
		System.out.println(India1.size());
		//display Nashik
		System.out.println(India1.get(1).get(1));
		
		//display me the names of 1st cities of each state   Pune Jaipur Surat
		
		for(int i=0;i<India1.size();i++)
		{
			System.out.println(India1.get(i).get(0));
		}
	}

}
//[Jaipur, Churu, Udaipur], Jaisalmer
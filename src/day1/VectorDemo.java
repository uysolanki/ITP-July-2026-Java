package day1;

import java.util.List;
import java.util.Vector;

public class VectorDemo {

	public static void main(String[] args) {
//		Vector<Integer> v1=new Vector();    //NoArgs
//											//Capacity : default 10
//											//increment : default double
//		
//		System.out.println(v1.capacity());   //10
//		System.out.println(v1.size());       //0
//		
//		v1.add(1);
//		
//		System.out.println(v1.capacity());   //10
//		System.out.println(v1.size());       //1
//		
//		for(int i=2;i<=10;i++)
//			v1.add(i);
//		
//		System.out.println(v1.capacity());   //10
//		System.out.println(v1.size());       //10
//		
//		v1.add(1);
//		
//		System.out.println(v1.capacity());   //20
//		System.out.println(v1.size());       //11
//		
		
//		Vector<Integer> v2=new Vector(15); 
//											//Single Para
//											//Capacity : user defined 15
//											//increment : default double
//	
//		System.out.println(v2.capacity());   //20
//		System.out.println(v2.size());       //11
//		
//		for(int i=1;i<=16;i++)
//			v2.add(i);
//		
//		System.out.println(v2.capacity());   //15
//		System.out.println(v2.size());       //15
//		
//		
			Vector<Integer> v3=new Vector(15,5); 
										//Double Para
										//Capacity : user defined 15
										//increment : user definef 5

			System.out.println(v3.capacity());   //20
			System.out.println(v3.size());       //11
			
			for(int i=1;i<=16;i++)
			v3.add(i);
			
			System.out.println(v3.capacity());   //15
			System.out.println(v3.size());       //15
	}

}

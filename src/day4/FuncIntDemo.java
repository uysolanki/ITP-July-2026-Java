package day4;

public class FuncIntDemo {

	public static void main(String[] args) {
		MyString s1=(str)->{
			return str.length();
		};
		
		System.out.println(s1.myLength("PineApple"));

		MyString s2=String::length;
		System.out.println(s2.myLength("Virat Kohli"));
		
		
		
	}

}

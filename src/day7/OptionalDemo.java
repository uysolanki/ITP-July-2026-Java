package day7;

public class OptionalDemo {

	public static void main(String[] args) {
		String name=test(2);
		System.out.println(name.length());

	}

	private static String test(int i) {
		if(i==1)
			return "Alice";
		else
			return null;
	}

}

package day7;

import java.util.Optional;

public class OptionalOrElseGet {

	public static void main(String[] args) {
		int empId=2;
		Optional<String> name=test(empId);
		
		String result=name.orElseGet(()->test1(empId));
		System.out.println(result);
		
	}

	private static Optional<String> test(int i) {
		if(i==1)
			return Optional.of("Alice");
		else
			return Optional.empty();
	}
	
	private static String test1(int i) {
		return "Apple";
	}

}

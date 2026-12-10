package day7;

import java.util.Optional;

public class OptionalOrElse {

	public static void main(String[] args) {
		Optional<String> name=test(2);
		
		String result=name.orElse("Record not found");
		System.out.println(result);
		
	}

	private static Optional<String> test(int i) {
		if(i==1)
			return Optional.of("Alice");
		else
			return Optional.empty();
	}

}

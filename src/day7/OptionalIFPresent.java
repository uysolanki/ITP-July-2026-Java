package day7;

import java.util.Optional;

public class OptionalIFPresent {

	public static void main(String[] args) {
		Optional<String> name=test(1);
	
		//downstream
		name.ifPresent((n)->System.out.println(n + " is my favourite Student"));
	}

	private static Optional<String> test(int i) {
		if(i==1)
			return Optional.of("Alice");
		else
			return Optional.empty();
	}

}

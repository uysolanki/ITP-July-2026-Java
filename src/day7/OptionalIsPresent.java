package day7;

import java.util.Optional;

public class OptionalIsPresent {

	public static void main(String[] args) {
		Optional<String> name=test(2);
		
		String result=name.orElse("Record not found");   //orElse should be of the same datatype
		System.out.println(result);
		
	
		
		
		
		if(name.isPresent())								//if you want different datatype then use isPresent
		{
		System.out.println(name);
		}
		else
		{
		int n=8;
		System.out.println(n*n);
		}
	}

	private static Optional<String> test(int i) {
		if(i==1)
			return Optional.of("Alice");
		else
			return Optional.empty();
	}

}

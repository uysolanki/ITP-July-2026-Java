package day7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;import java.util.stream.Collectors;

public class OptionalOrElseThrow {

	public static void main(String[] args) {
		int empId=1;
		Optional<Student> name=getStudent(empId);
		
		try
		{
			name.orElseThrow(()-> new StudentNotFoundException("Student with ID "+empId+ " does not exist"));
		}
		catch(StudentNotFoundException ex)
		{
			System.out.println(ex.getMessage());
		}
		
		
	}

	private static Optional<Student> getStudent(int i) {
		if(i==1)
			return Optional.of(new Student(18,"Virat",78.5));
		else
			return Optional.empty();
	}
	
	
	
	
	
	

}

package day7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;import java.util.stream.Collectors;

public class OptionalMap {

	public static void main(String[] args) {
		int empId=1;
		Optional<Student> name=getStudent(empId);
		
		String result=name.map(Student::getStudentName).get();
		
		System.out.println(result);
		
		
		Optional<List<Student>> students=getStudents();
		System.out.println(students.get());
		
		Optional<Object> studentNamesList= students.map(list-> list.stream().map(Student::getStudentName));   //[{}{}] => ["",""]
		
		List<String> studNames=students.map(list -> list.stream().map(Student::getStudentName).toList()).get();
		System.out.println(studNames);
	}

	private static Optional<Student> getStudent(int i) {
		if(i==1)
			return Optional.of(new Student(18,"Virat",78.5));
		else
			return Optional.empty();
	}
	
	
	
	private static Optional<List<Student>> getStudents() {
			return Optional.of(new ArrayList(Arrays.asList(new Student(18,"Virat",78.5),new Student(45,"Rohit",88.5))));
	}
	
	

}

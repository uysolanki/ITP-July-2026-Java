package day5;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


public class StreamAPIDemo {

	public static void main(String[] args) {
		ObjectMapper mapper = new ObjectMapper();
		 List<Employee> employees=null;
       try {
           employees = mapper.readValue(
           	//new File("D:\\EclipseJavaprogs2\\Test\\json\\employee.json"),	      //absolute path
               new File("data/employee2.json"),									  //relative path
               new TypeReference<List<Employee>>() {}
           );
           
       } catch (Exception e) {
           e.printStackTrace();
       }

		 employees.stream().forEach(System.out::println);
		 
		double maxSalary= employees.stream()
		 .mapToDouble(emp->emp.getSalary())
		 .max().orElse(0.0);
		
		System.out.println(maxSalary);
		
		
		List<String> distinctProjectNames=
		employees.stream()
		.flatMap(emp->emp.getProjects().stream()) //1 D list of all projects[{},{},{}]
		.map(Project::getProjectName)   //[{},{},{}] ==> ["A","A","B"]
		.distinct()  // ["A","B"]
		.toList();
		
		System.out.println(distinctProjectNames);
		
		
		
		List<String> distinctCityNames=
				employees.stream()
				.map(emp->emp.getAddress().getCity())
				.distinct()
				.toList();
		
		System.out.println(distinctCityNames);
		
		
		List<String> distinctCityNames1=
				employees.stream()
				.map(Employee::getAddress)
				.map(Address::getCity)
				.distinct()
				.toList();
		
		System.out.println(distinctCityNames1);
		
		//display the year of joining of 1st employee
		
		int yearOfJoiningOf1stEmployee=employees.stream()
		.mapToInt(Employee::getYearOfJoining)
		.min().orElse(0);
		
		System.out.println(yearOfJoiningOf1stEmployee);
		
		//display the name of emp who has joined the co first
		TreeSet<Employee> months=new TreeSet();
		
		Employee e1 = new Employee(
                1, "Alice", 28, "Female", "IT", 2020, 75000,
                new Address(101, "MG Road", "Pune", 411001, "Apartment"),
                new ArrayList<>(java.util.Arrays.asList(
                        new Project(1, "E-Commerce", 500000, "Completed"),
                        new Project(2, "Banking App", 800000, "In Progress")
                ))
        );

        Employee e2 = new Employee(
                2, "Bob", 32, "Male", "HR", 2018, 65000,
                new Address(202, "FC Road", "Mumbai", 400001, "Flat"),
                new ArrayList<>(java.util.Arrays.asList(
                        new Project(3, "Recruitment Portal", 300000, "Completed"),
                        new Project(4, "Employee Management", 450000, "In Progress")
                ))
        );

        Employee e3 = new Employee(
                3, "Charlie", 26, "Male", "Finance", 2022, 55000,
                new Address(303, "Park Street", "Kolkata", 700016, "Bungalow"),
                new ArrayList<>(java.util.Arrays.asList(
                        new Project(5, "Payroll System", 600000, "In Progress"),
                        new Project(6, "Tax Calculator", 200000, "Completed")
                ))
        );

        Employee e4 = new Employee(
                4, "Diana", 30, "Female", "IT", 2019, 90000,
                new Address(404, "Brigade Road", "Bangalore", 560001, "Apartment"),
                new ArrayList<>(java.util.Arrays.asList(
                        new Project(7, "Hospital Management", 900000, "Completed"),
                        new Project(8, "Online Shopping", 700000, "In Progress"),
                        new Project(9, "Inventory System", 400000, "Pending")
                ))
        );

        Employee e5 = new Employee(
                5, "Edward", 35, "Male", "Marketing", 2016, 85000,
                new Address(505, "Anna Salai", "Chennai", 600002, "Villa"),
                new ArrayList<>(java.util.Arrays.asList(
                        new Project(10, "Digital Marketing", 250000, "Completed"),
                        new Project(11, "Customer Analytics", 350000, "In Progress")
                ))
        );
		months.add(e1);
		months.add(e2);
		months.add(e3);
		months.add(e4);
		months.add(e5);
		
		months.stream()
		.forEach(System.out::println);
		
		System.out.println("*****");
		months.stream()
		.sorted(Comparator.comparing(Employee::getSalary).reversed())
		.forEach(System.out::println);
		
		
		System.out.println("*****");
		String enameWithMaxSalary=months.stream()
		.sorted(Comparator.comparing(Employee::getSalary).reversed())
		.findFirst()
		.map(Employee::getName)
		.orElse("");
		
		System.out.println(enameWithMaxSalary);
		
		 
	}
	
	

}

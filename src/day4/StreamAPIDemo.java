package day4;

import java.io.File;
import java.util.List;
import java.util.stream.Collectors;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


public class StreamAPIDemo {

	public static void main(String[] args) {
		ObjectMapper mapper = new ObjectMapper();
		 List<Employee> employees=null;
       try {
           employees = mapper.readValue(
           	//new File("D:\\EclipseJavaprogs2\\Test\\json\\employee.json"),	   //absolute path
               new File("data/emp.json"),									  //relative path
               new TypeReference<List<Employee>>() {}
           );
           
       } catch (Exception e) {
           e.printStackTrace();
       }

		 System.out.println(employees);
		 //collect the male employees into a list and display the list
		 //solution 1
		 List<Employee> maleEmployees0= employees.stream()  // e1,e2,e3 ---filter-->   e2,e3   ---> [e2,e3]
		 .filter((emp)->{
			 return emp.getGender().equals("male");
		 }).toList();    //toList java 16 onwards
		 System.out.println(maleEmployees0);
		 
		 //solution 2
		 List<Employee> maleEmployees1= employees.stream()
				 .filter((emp)->{
					 return emp.getGender().equals("male");
				 }).collect(Collectors.toList());  //toList java 8 to 15 onwards
		 
		 System.out.println(maleEmployees1);
		 
		 
		 List<Employee> maleEmployees2= employees.stream()  // e1,e2,e3 ---filter-->   e2,e3   ---> [e2,e3]
				 .filter(emp-> emp.getGender().equals("male")).toList();    //toList java 16 onwards
				 System.out.println(maleEmployees2);
				 
		List<Employee> maleEmployees3= employees.stream()  // e1,e2,e3 ---filter-->   e2,e3   ---> [e2,e3]
				.filter(StreamAPIDemo::checkMale).toList();    //toList java 16 onwards
				System.out.println(maleEmployees3);
				
		//display the employees details having name >=7 chars 
	
		System.out.println("******");
		employees.stream()
		.filter(emp->emp.getEmpName().length()>=7)
		.forEach(emp->System.out.println(emp));
		
		System.out.println("******");
		employees.stream()
		.forEach(emp->System.out.println(emp));
		
		
		System.out.println("******Using MR");
		employees.stream()
		.forEach(System.out::println);
		System.out.println("***************");
		
		
		//display name of all male employees
		List<String> maleNames=employees.stream()		//e1(Pratima) ,e2(TBPS), e3(Vishal)
		.filter(emp-> emp.getGender().equals("male"))   // e2(TBPS), e3(Vishal)
		.map(emp->emp.getEmpName())
		.toList();
		
		System.out.println(maleNames);
		//collect the name of all male employees into a list and display the list 
		List<String> maleNames1=employees.stream()		//e1(Pratima) ,e2(TBPS), e3(Vishal)
		.filter(emp-> emp.getGender().equals("male"))   // e2(TBPS), e3(Vishal)
		.map(Employee::getEmpName)
		.toList();
				
		System.out.println(maleNames1);
		
		//display the name of all male employees
		employees.stream()		
		.filter(emp-> emp.getGender().equals("male"))
		.map(Employee::getEmpName)
		.forEach(System.out::println);
		
		employees.stream()		
		.filter(emp-> emp.getGender().equals("male"))
		.map(Employee::getEmpName)
		.forEach(str->System.out.println("Employee Name "+str));
		
		

		
	}
	
	public static boolean checkMale(Employee emp)
	{
		if(emp.getGender().equalsIgnoreCase("male"))
			return true;
		else
			return false;
	}

}

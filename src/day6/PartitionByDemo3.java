package day6;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import day5.Employee;

public class PartitionByDemo3 {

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

      Map<Boolean,List<Employee>> hashmap=employees.stream()
    		  .collect(Collectors.partitioningBy(emp->emp.getYearOfJoining()>2020));
      
      
      Map<Boolean,Long> hashmap1=employees.stream()
    		  .collect(Collectors.partitioningBy(emp->emp.getYearOfJoining()>2010,Collectors.counting()));
      System.out.println(hashmap1);
      
      Map<Boolean,List<String>> hashmap2=employees.stream()
    		  .collect(Collectors.partitioningBy(emp->emp.getYearOfJoining()>2010,Collectors.mapping(Employee::getName, Collectors.toList())));
      
      System.out.println(hashmap2);
	} 

}
//false=["A","B"]
//true=["C","D"]
package day2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class List2D2 {

	public static void main(String[] args) {
		
		Employee e1=new Employee();
		e1.setDoj("2024-12-03");
		e1.setEmpId(1);
		e1.setEmpName("Alice");
		e1.setGender("female");
		e1.setSalary(800.0);
		
		Employee e2=new Employee();
		e2.setDoj("2024-12-03");
		e2.setEmpId(2);
		e2.setEmpName("Ben");
		e2.setGender("male");
		e2.setSalary(900.0);
		
		Employee e3=new Employee();
		e3.setDoj("2024-12-03");
		e3.setEmpId(3);
		e3.setEmpName("Chris");
		e3.setGender("male");
		e3.setSalary(1000.0);
		
		List<Employee> iTDeptEmployees=new ArrayList(Arrays.asList(e1,e2,e3));
		System.out.println(iTDeptEmployees);
		
		Employee e4=new Employee();
		e4.setDoj("2024-12-03");
		e4.setEmpId(4);
		e4.setEmpName("David");
		e4.setGender("male");
		e4.setSalary(800.0);
		
		Employee e5=new Employee();
		e5.setDoj("2024-12-03");
		e5.setEmpId(5);
		e5.setEmpName("Elcid");
		e5.setGender("female");
		e5.setSalary(900.0);
		
		Employee e6=new Employee();
		e6.setDoj("2024-12-03");
		e6.setEmpId(6);
		e6.setEmpName("Frank");
		e6.setGender("male");
		e6.setSalary(1000.0);
		
		List<Employee> salesDeptEmployees=new ArrayList(Arrays.asList(e4,e5,e6));
		System.out.println(salesDeptEmployees);
		
		List<List<Employee>> google=new ArrayList();
		google.add(salesDeptEmployees);
		google.add(iTDeptEmployees);
		
		//using google display me name of all female employees
		System.out.println("List of Female Employees Using classical for loop");
		for(int i=0;i<google.size();i++)
		{
			for(int j=0;j<google.get(i).size(); j++)
			{
				if(google.get(i).get(j).getGender()=="female")
				{
					System.out.println(google.get(i).get(j).getEmpName());
				}
			}
		}
		
		
		System.out.println("List of Female Employees Using enhanced for loop");
		for(List<Employee> depts:google)
		{
			for(Employee emp:depts)
			{
				if(emp.getGender()=="female")
				{
					System.out.println(emp.getEmpName());
				}
			}
		}
		
		//display name of employees in IT dept whose sal > 900
		System.out.println("name of employees in IT dept whose sal > 900");
			for(Employee emp:google.get(1))
			{
				if(emp.getSalary() >= 900)
				{
					System.out.println(emp.getEmpName());
				}
			}
		
	}

}

package day10;

public class EmpDemo {

	public static void main(String[] args) throws CloneNotSupportedException {
		Employee e1=new Employee(18, "Virat", 800.0, "male", "16-12-2021");
		System.out.println(e1.getEmpName());
		Employee e2=new Employee(e1);
		System.out.println(e1.getEmpName());
		
		//Manager m1=new Manager();
	
		System.out.println(e1);
		System.out.println(e2);
		System.out.println(e1==e2);
		
		
		Employee e3= (Employee) e1.clone();
		System.out.println(e3);
		System.out.println(e1==e3);
		
	}

}

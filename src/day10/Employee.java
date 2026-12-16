package day10;

public class Employee implements Cloneable{

	protected int empId;
	protected String empName;
	protected double salary;
	protected String gender;
	protected String doj;
	
	public Employee() {					//NoArgs Constructor
		System.out.println("Virat ");
	}
	public Employee(int empId, String empName, double salary, String gender, String doj) {  //AllArgs Constructor
		//
		this.empId = empId;
		this.empName = empName;
		this.salary = salary;
		this.gender = gender;
		this.doj = doj;
	}
	
	public Employee(Employee temp) {		//Copy Constructor
		//
		this.empId = temp.empId;
		this.empName = temp.empName;
		this.salary = temp.salary;
		this.gender = temp.gender;
		this.doj = temp.doj;
	}
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getDoj() {
		return doj;
	}
	public void setDoj(String string) {
		this.doj = string;
	}
	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", salary=" + salary + ", gender=" + gender
				+ ", doj=" + doj + "]";
	}
	
	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
	
	@Override
	protected void finalize() throws Throwable {
		// TODO Auto-generated method stub
		super.finalize();
	}
}

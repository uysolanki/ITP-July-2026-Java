package day10;

public class Manager extends Employee{
	
	private double travelAllowance;
	private double bonus;
	
	Manager(double travelAllowance)
	{
		this.travelAllowance=travelAllowance;
	}
	public Manager() {
		this(100.0);
		System.out.println("Kohli");
	}
	
	

}

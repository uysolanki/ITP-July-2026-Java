package day7;


public class Student {
	private int rno;
	private String studentName;
	private double per;
	

	public Student() {}
	public Student(int rno, String studentName, double per) {
		super();
		this.rno = rno;
		this.studentName = studentName;
		this.per = per;
	}
	public int getRno() {
		return rno;
	}
	public void setRno(int rno) {
		this.rno = rno;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public double getPer() {
		return per;
	}
	public void setPer(double per) {
		this.per = per;
	}
	@Override
	public String toString() {
		return "Student [rno=" + rno + ", studentName=" + studentName + ", per=" + per + "]";
	}
}

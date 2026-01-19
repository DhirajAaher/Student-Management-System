package StudentManagementSystem;

public class Student {
	private int studentId;
	private String studentName;
	private double mobileNo;
	private int std;
	private int lastmarks;
	public Student(int studentId, String studentName, double mobileNo, int std, int lastmarks) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.mobileNo = mobileNo;
		this.std = std;
		this.lastmarks = lastmarks;
	}
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public double getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(double mobileNo) {
		this.mobileNo = mobileNo;
	}
	public int getStd() {
		return std;
	}
	public void setStd(int std) {
		this.std = std;
	}
	public int getLastmarks() {
		return lastmarks;
	}
	public void setLastmarks(int lastmarks) {
		this.lastmarks = lastmarks;
	}
	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + ", mobileNo=" + mobileNo + ", std="
				+ std + ", lastmarks=" + lastmarks + "]";
	}
	
	public void display() {
		System.out.println( "Student [studentId=" + studentId + ", studentName=" + studentName + ", mobileNo=" + mobileNo + ", std="
				+ std + ", lastmarks=" + lastmarks + "]");
		
	}

}

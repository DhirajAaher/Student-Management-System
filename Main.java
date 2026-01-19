package StudentManagementSystem;
import java.util.Scanner;
public class Main {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int ch;
		Service s=new ServiceImpl();
		do {
			System.out.println("--------Student Management System.---------");
			System.out.println("1.Add Student");
			System.out.println("2.Update Student");
			System.out.println("3.Search Student");
			System.out.println("4.view Student");
			System.out.println("5.delete Student");
			System.out.println("6.Count of Student");
			System.out.println("0.Exit");
			
			System.out.println("Enter Your Choice");
			 ch=sc.nextInt();
			
			switch(ch)
			{
			case 1:
				System.out.println("Enter id,name,mno,std and last standard marks");
				int studentId=sc.nextInt();
				String studentName=sc.next();
				double mobileNo=sc.nextDouble();
				int std=sc.nextInt();
				int lastmarks=sc.nextInt();
				Student student=new Student(studentId,studentName,mobileNo,std,lastmarks);
				s.addStudent(student);
				break;
			case 2:
				System.out.println("Enter id to update student");
				int updateId=sc.nextInt();
				s.updateStudent(updateId);
				break;
			case 3:
				System.out.println("Enter id to search student");
				int searchId=sc.nextInt();
				s.searchStudent(searchId);
				break;
			case 4:
				s.viewStudent();
				break;
			case 5:
				System.out.println("Enter id to delete student record");
				int deleteId=sc.nextInt();
				s.deleteStudent(deleteId);
				break;
			case 6:
				s.countStudent();
				break;
			case 0 :
				System.out.println("Exit from system.Thank you!!!");
				break;
			default :
				System.out.println("Invalid choice");
			
			}
		}
		while(ch!=0);
	}

}

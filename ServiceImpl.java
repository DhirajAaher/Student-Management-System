package StudentManagementSystem;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class ServiceImpl implements Service {
	ArrayList<Student> list=new ArrayList<Student>();
	int count=0;
	Scanner sc=new Scanner(System.in);
	@Override
	public void addStudent(Student student) {
	list.add(student);
	System.out.println("Student added successfully.");
	System.out.println(list);
	count++;
	}

	@Override
	public void updateStudent(int updateId) {
		for(Student s:list)
		{
			if(s.getStudentId()==updateId)
			{
				System.out.println("Enter name,mno,std and last standard marks to update");
				String name=sc.next();
				double mno=sc.nextDouble();
				int std=sc.nextInt();
				int marks=sc.nextInt();
				
				s.setStudentId(updateId);
				s.setStudentName(name);
				s.setMobileNo(mno);
				s.setStd(std);
				s.setLastmarks(marks);
				
				System.out.println(s);
				
			}
			else {
			System.out.println("Stdent not found to update.");
		}}
		
	}

	@Override
	public void searchStudent(int searchId) {
		for(Student s:list)
		{
			if(s.getStudentId()==searchId)
			{
				System.out.println(s);
			}
			else {
			System.out.println("Student not found.");
		}
		}
		
		
	}

	@Override
	public void viewStudent() {
		if(list.isEmpty())
		{
			System.out.println("Student not available");
		}
		else
		{
			for(Student s:list)
			{
				s.display();
			}
		}
		
	}

	@Override
	public void deleteStudent(int deleteId) {
		Iterator<Student> it=list.iterator();
		boolean found=false;
		while(it.hasNext())
		{
			Student s=it.next();
			if(s.getStudentId()==deleteId)
			{
				it.remove();
				
				found=true;
				break;
			}
		}
			if(found)
			{
				System.out.println("Student Deleted Successfully.");
				count--;
			}
			else
			{
				System.out.println("Student not found");
			}
		}
	
	@Override
	public int countStudent() {
		System.out.println("Total student="+count);
		
		return count;
	}

}

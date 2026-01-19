package StudentManagementSystem;

public interface Service {
	public void addStudent(Student student);
	public void updateStudent(int id);
	public void searchStudent(int id);
	public void viewStudent();
	public void deleteStudent(int id);
	public int countStudent();

}

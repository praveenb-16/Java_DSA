package day_2;

public class student_constructor {
	static class Student{
		int id;
		String Name;
		
		Student(int id, String Name){
			this.id = id;
			this.Name = Name;
		}
		
		void display() {
			System.out.println("Student Id:" + id );
			System.out.println("Student Name: "+ Name);
			
		}
		
	}
	public static void main(String []args) {
		Student s1 = new Student(101,"Ravi");
		s1.display();
	}
	

}

package day_2;

class Student {
	int id;
	String name;
	String course;

	
	

	Student(int id, String name) {
		this(id, name, "Computer Science"); 
	}

	
	Student(int id, String name, String course) {
		this.id = id;         
		this.name = name;
		this.course = course;
	}

	void display() {
		System.out.println("ID: " + id + " | Name: " + name + " | Course: " + course);
	}
}


public class constructor_overloading {
	public static void main(String[] args) {
		                         
		Student s1 = new Student(101, "Ravi");              
		Student s2 = new Student(102, "Ram", "AI & DS");  

		s1.display();
		s2.display();
		
	}
}

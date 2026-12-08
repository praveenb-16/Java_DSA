package day_2;


class Person {
	String name;
	int age;

	Person(String name, int age) {
		this.name = name;
		this.age = age;
	}

	void displayPerson() {
		System.out.println("Name: " + name + " | Age: " + age);
	}
}


class Employee extends Person {
	int empId;
	double salary;

	Employee(String name, int age, int empId, double salary) {
		super(name, age); 
		this.empId = empId;
		this.salary = salary;
	}

	void displayEmployee() {
		displayPerson();
		System.out.println("Employee ID: " + empId + " | Salary: " + salary);
	}
}

public class single_inheritance {
	public static void main(String[] args) {
		Employee emp = new Employee("Arun", 28, 501, 65000.0);
		emp.displayEmployee();
	}
}

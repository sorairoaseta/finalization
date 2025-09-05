package exercise1_bookStudent;

public class Student {
	
	String name;
	int id;
	
	Student(String name, int id) {
		this.name = name;
		this.id = id;
	}
	
	void displayInfo() {
		System.out.println("Name: " + this.name);
		System.out.println("Student ID: " + this.id);
	}

}

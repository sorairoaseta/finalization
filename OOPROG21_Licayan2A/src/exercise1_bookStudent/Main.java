package exercise1_bookStudent;

public class Main {
	public static void main(String[] args) {
		Book book = new Book();
		book.displayInfo();
		
		Student student = new Student("John Doe", 123456);
		student.displayInfo();
	}
	
}

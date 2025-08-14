package GuviAssignment5;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StudentFilter {
	public static void main(String[] args) {
		
		// Create a List to store student names
		List<String> Students = new ArrayList<>();
		
		// Add student names 
		Students.add("Anbu");
		Students.add("Akash");
		Students.add("Prakash");
		Students.add("Divya");
		Students.add("Dharshini");
		Students.add("Arivu");
		Students.add("Arun");
		Students.add("Karupppu");
		
		
		// Use lambda expression and Stream API to filter students
		List<String> AStudents = Students.stream()
				.filter(name ->name.startsWith("A"))
				.collect(Collectors.toList());
		
		
		// Print the filtered list
		System.out.println("Name start with A = "+AStudents);
	}

}

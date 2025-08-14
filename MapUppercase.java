package GuviAssignment5;
import java.util.stream.*;

public class MapUppercase {
	public static void main(String[] args) {
		Stream<String> name = Stream.of("aBc","d","ef");
		Stream<String> upperCaseNames = name.map(String::toUpperCase);
		upperCaseNames.forEach(System.out::println);
		
	}

}

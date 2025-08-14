package GuviAssignment5;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StringEmptyProg {
	public static void main(String[] args) {
		List<String> str = Arrays.asList("abc","","bc","efg","abcd","","jkl");
		List<String> nonEmptyStrings = str.stream()
				.filter(str1 -> !str.isEmpty())
				.collect(Collectors.toList());
		System.out.println("list have non empty Strings ="+nonEmptyStrings);
		
		
	}

}
	
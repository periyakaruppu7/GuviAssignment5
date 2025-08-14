package GuviAssignment5;
import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class AgeCalculator {
    public static void main(String[] args) {
    	
    	
        // Create Scanner object for input
        Scanner scanner = new Scanner(System.in);
        

        // Prompt user for birthdate
        System.out.print("Enter your birthdate (yyyy-mm-dd): ");
        String birthDateStr = scanner.nextLine();

        
        // Parse the input string to LocalDate
        LocalDate birthDate = LocalDate.parse(birthDateStr);
        
      
        LocalDate currentDate = LocalDate.now(); // Current date
        

        // Calculate the period between birthdate and current date
        Period age = Period.between(birthDate, currentDate);

        // Output the age
        System.out.printf("Your age is: %d years, %d months, and %d days.%n",
                age.getYears(), age.getMonths(), age.getDays());

        // Close scanner
        scanner.close();
    }
}

import java.util.Scanner;

public class Tiongco {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // INPUT
        // System.out.print("Name: ");
        String name = input.nextLine();
        // System.out.print("QuarterOne: ");
        int quarterOne = input.nextInt();
        // System.out.print("QuarterTwo: ");
        int quarterTwo = input.nextInt();
        // System.out.print("QuarterThree: ");
        int quarterThree = input.nextInt();
        // System.out.print("QuarterFour: ");
        int quarterFour = input.nextInt();
        
        // CODE
        double average = (quarterOne + quarterTwo + quarterThree + quarterFour) / 4.0; 
        
        // OUTPUT
        System.out.printf("Name: %s%n", name);
        System.out.printf("Average: %.2f%n", average);
        
        // IF ELSE PART 1
        if (average >= 90) {
            System.out.println("Descriptor: Outstanding");
        } else if (average >= 85) {
            System.out.println("Descriptor: Very Satisfactory");
        } else if (average >= 80) {
            System.out.println("Descriptor: Satisfactory");
        } else if (average >= 75) {
            System.out.println("Descriptor: Fairly Satisfactory");
        } else if (average <= 75) {
            System.out.println("Descriptor: Did Not Meet Expectations");
        }
        
        // IF ELSE PART 2
        if (average >= 75) {
            System.out.println("Remarks: Passed");
        } else if (average <= 75) {
            System.out.println("Remarks: Failed");
        }
        
        // IF ELSE PART 3
        if (average >= 98) {
            System.out.println("Honor: With Highest Honors");
        } else if (average >= 95) {
            System.out.println("Honor: With High Honors");
        } else if (average >= 90) {
            System.out.println("Honor: With Honors");
        } else if (average <= 90) {
            System.out.println("Honor: None");
        }
    }
}

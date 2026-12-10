import java.util.Scanner;

public class Tiongco {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
        // FINAL
        final double MINIMUM_FARE = 13.00;
        final double DISCOUNT = 0.20;
        
        // INPUT
        System.out.print("Letter ");
        char letter = input.next().charAt(0);
        
        // CODE
        double fare;
        if (letter == 'S') {
            System.out.println("Passenger: Student");
            fare = MINIMUM_FARE - MINIMUM_FARE * DISCOUNT;
        } else if (letter == 'C') {
            System.out.println("Passenger: Senior Citizen");
            fare = MINIMUM_FARE - MINIMUM_FARE * DISCOUNT;
        } else if (letter == 'P') {
            System.out.println("Passenger: PWD");
            fare = MINIMUM_FARE - MINIMUM_FARE * DISCOUNT;
        } else {
            System.out.println("Passenger: Regular");
            fare = MINIMUM_FARE;
        }
        
        // OUTPUT
        System.out.printf("Fare: P%.2f%n", fare);
    }
}
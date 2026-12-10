import java.util.Scanner;

public class Tiongco {
    public static void main(String[] args) {
        // INPUT
        Scanner input = new Scanner(System.in);
        int rows = input.nextInt();
        int columns = input.nextInt();
        
        // VALUES
        int seat = 1;
        
        // LOOP
        for (int row = 1; row <= rows; row++) {
            System.out.println("Row " + row + ":");
            
            for (int col = 1; col <= columns; col++) {
                System.out.printf("%4d", seat);
                seat++;
            }
            System.out.println();
        }
        System.out.printf("Total Seats: %d%n", seat - 1);
    }
}
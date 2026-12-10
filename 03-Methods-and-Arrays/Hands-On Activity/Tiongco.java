import java.util.Scanner;

public class Tiongco {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] favNumbers = new int[5];
        for (int i = 0; i < 5; i++) {
            favNumbers[i] = input.nextInt();
        }
        
        System.out.print("Your favorite numbers are:\n");
        
        for (int i = 0; i < 5; i++) {
            System.out.println("Number " + (i + 1) + ": " + favNumbers[i]);
        }
    }
}
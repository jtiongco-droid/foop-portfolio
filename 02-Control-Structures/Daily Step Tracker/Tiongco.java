import java.util.Scanner;

public class Tiongco {
    public static void main(String[] args) {
        final int FINAL_GOAL = 10000;
        Scanner input = new Scanner(System.in);
        int numberDays = input.nextInt();
        
        int total = 0;
        int goalDays = 0;
        for (int day = 1; day <= numberDays; day++) {
            int stepsCount = input.nextInt();
            System.out.println("Day " + day + ": " + stepsCount + " steps");
            total += stepsCount;
            if (stepsCount >= FINAL_GOAL) {
                goalDays++;
            }
        }
        
        double average = (double) total / numberDays;
        System.out.printf("Total Steps: %d%n", total);
        System.out.printf("Average Steps: %.2f%n", average);
        System.out.printf("Days Goal Reached: %d%n", goalDays);
    }
}
import java.util.Scanner;

public class Tiongco {
    public static void main(String[] args) {
        // INPUT
        Scanner input = new Scanner(System.in);
        String exercise = input.nextLine();
        int sets = input.nextInt();
        int reps = input.nextInt();
        
        // OUTPUT PART 1
        System.out.printf("Exercise: %s%n", exercise);
        
        // LOOP
        for (int set = 1; set <= sets; set++) {
            System.out.print("Set " + set + ": ");
            for (int rep = 1; rep <= reps; rep++) {
                System.out.print(rep);
                if (rep < reps) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        
        // OUTPUT PART 2
        int totalReps = sets * reps;
        System.out.printf("Total Reps: %d%n", totalReps);
    }
}
import java.util.Scanner;

public class Tiongco {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("How many grades will you input? ");
        int n = input.nextInt();
        int[] manyGrades = new int[n];
        
        // VALUES
        int pass = 0;
        int fail = 0;
        
        for (int i = 0; i < n; i++) {
            System.out.print("Enter grade " + (i + 1) + ": ");
            manyGrades[i] = input.nextInt();
        }
        
        for (int i = 0; i < n; i++) {
            if (manyGrades[i] >= 75) {
            pass++;
        } else {
            fail++;
        }
        
    }
    
    System.out.print("Results\n");
    System.out.printf("Pass: %d%n", pass);
    System.out.printf("Fail: %d%n", fail);
    
    }
}
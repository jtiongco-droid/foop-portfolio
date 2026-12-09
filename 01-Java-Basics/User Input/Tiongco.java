import java.util.Scanner;

public class Tiongco{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Written Work: ");
        double WW = input.nextDouble();
        System.out.print("Performance Task: ");
        double PT = input.nextDouble();
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Written Work: %.2f%n", WW);
        System.out.printf("Performance Task: %.2f%n", PT);
        
        double GBWW = (WW * 0.20);
        double GBPT = (PT * 0.50);
        double GBE = GBWW + GBPT;
        System.out.printf("Grade Before Exam: %.2f%n", GBE);
        
        double ME = 75 - GBE;
        double ESN = ME / 0.30;
        System.out.printf("Exam Score Needed: %.2f%n", ESN);
        
        double PE = 100 * 0.30;
        double HPG = PE + GBE;
        System.out.printf("Highest Possible Grade: %.2f", HPG);
    }
}
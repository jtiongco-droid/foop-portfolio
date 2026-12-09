import java.util.Scanner;

public class Tiongco{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        // System.out.print("Name: ");
        String name = input.nextLine();
        // System.out.print("Weight: ");
        double weight = input.nextDouble();
        // System.out.print("Height: ");
        double height = input.nextDouble();
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weight: %.2f kg%n", weight);
        double height_meters = height / 100;
        System.out.printf("Height: %.2f m%n", height_meters);
        
        double H2 = (height_meters * height_meters);
        double bmi = (weight / H2);
        System.out.printf("BMI: %.2f%n", bmi);
        
        double LOWEST_NORMAL = 18.5;
        int OVERWEIGHT = 25;
        boolean normal = bmi >= LOWEST_NORMAL && bmi < OVERWEIGHT;
        System.out.printf("Normal BMI: %b%n", normal);
    }
}

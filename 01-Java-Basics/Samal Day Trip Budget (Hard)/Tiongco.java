import java.util.Scanner;

public class Tiongco{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        // Confirmed Data
        double boatfare = 30.00;
        double beachfee = 150.00;
        double cottagefee = 1500.00;
        
        // Input
        // System.out.print("Leader: ");
        String leader = input.nextLine();
        // System.out.print("Group Size: ");
        int groupsize = input.nextInt();
        // System.out.print("Total Travel Time: ");
        int ttt = input.nextInt();
        // System.out.print("Budget Per Person: ");
        int bpp = input.nextInt();
        
        // Calculations
        double boatfaredouble = boatfare * 2;
        double boatfaremax = boatfaredouble * groupsize;
        double entrancefee = groupsize * beachfee;
        double cottageforall = cottagefee;
        double currentfee = boatfaremax + entrancefee;
        double totalfee = currentfee + cottageforall;
        double perperson = totalfee / groupsize;
        int ttthrver = ttt / 60;
        int tttallver = ttt % 60;
        boolean withinbudget = bpp >= perperson;
        
        // Outputs
        System.out.printf("Day Trip to \"Island Garden City of Samal\" %n");
        System.out.printf("Leader: %s%n", leader);
        System.out.printf("Group Size: %d%n", groupsize);
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", boatfaremax);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", entrancefee);
        System.out.printf("%-14s%12.2f%n", "Cottage", cottageforall);
        System.out.printf("%-14s%12.2f%n", "Total", totalfee);
        System.out.printf("%-14s%12.2f%n", "Per Person", perperson);
        System.out.printf("Travel Time: %d hr %d min %n", ttthrver, tttallver);
        System.out.printf("Within Budget: %b%n", withinbudget);
    }
}
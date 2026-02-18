import java.util.Scanner;

public class World {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter current world population: ");
            double population = scanner.nextDouble();

            System.out.print("Enter annual growth rate (e.g. 0.011 for 1.1%): ");
            double growthRate = scanner.nextDouble();

            System.out.println("\nEstimated World Population Growth:");

            System.out.println("After 1 year: " + (population * Math.pow(1 + growthRate, 1)));
            System.out.println("After 2 years: " + (population * Math.pow(1 + growthRate, 2)));
            System.out.println("After 3 years: " + (population * Math.pow(1 + growthRate, 3)));
            System.out.println("After 4 years: " + (population * Math.pow(1 + growthRate, 4)));
            System.out.println("After 5 years: " + (population * Math.pow(1 + growthRate, 5)));
        }
    }



//BMI CALCULATOR.

import java.util.Scanner;
public class Main {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your weight in kilograms: ");
        int weight = scanner.nextInt();

        System.out.print("Enter your height in metres: ");
        int height = scanner.nextInt();

        int  bmi = weight / height * height ;

        System.out.println("This is your weight: " + weight);
        System.out.println("This is your height: " + height);
        System.out.println("This is your bmi: " + bmi);

        if (bmi < 18.5) {
            System.out.println("Underweight");
        } else if (bmi >= 18.5 && bmi < 25.0) {
            System.out.println("Normal weight");
        } else if (bmi >= 25.0 && bmi < 30.0) {
            System.out.println("Overweight");
        } else if (bmi >= 30.0 && bmi < 35.0) {
            System.out.println("Obesity (Class I)");
        } else if (bmi >= 35.0 && bmi < 40.0) {
            System.out.println("Obesity (Class II)");
        } else {
            System.out.println("Severe Obesity (Class III)");
        }



        }


    }

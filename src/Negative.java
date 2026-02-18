import java.util.Scanner;

public class Negative {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            int positiveCount = 0;
            int negativeCount = 0;
            int zeroCount = 0;

            System.out.print("Enter first number: ");
            int num1 = scanner.nextInt();
            if (num1 > 0) positiveCount++;
            else if (num1 < 0) negativeCount++;
            else zeroCount++;

            System.out.print("Enter second number: ");
            int num2 = scanner.nextInt();
            if (num2 > 0) positiveCount++;
            else if (num2 < 0) negativeCount++;
            else zeroCount++;

            System.out.print("Enter third number: ");
            int num3 = scanner.nextInt();
            if (num3 > 0) positiveCount++;
            else if (num3 < 0) negativeCount++;
            else zeroCount++;

            System.out.print("Enter fourth number: ");
            int num4 = scanner.nextInt();
            if (num4 > 0) positiveCount++;
            else if (num4 < 0) negativeCount++;
            else zeroCount++;

            System.out.print("Enter fifth number: ");
            int num5 = scanner.nextInt();
            if (num5 > 0) positiveCount++;
            else if (num5 < 0) negativeCount++;
            else zeroCount++;

            System.out.println("Positive numbers: " + positiveCount);
            System.out.println("Negative numbers: " + negativeCount);
            System.out.println("Zeros: " + zeroCount);
        }
    }


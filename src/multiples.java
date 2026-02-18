
    //Write an application that reads two integers, determines whether the first
//        number tripled is a multiple of the second number doubled, and prints the result. [Hint: Use the
//        remainder operator.]

import java.util.Scanner;
    public class multiples {
        public static void main (String[] args){
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter the first integer: ");
            int num1 = scanner.nextInt();

            System.out.print("Enter the second integer: ");
            int num2 = scanner.nextInt();

            int tripledFirst = num1 * 3;
            int doubledSecond = num2 * 2;

            if (tripledFirst % doubledSecond == 0) {
                System.out.println("Triple of the first number is a multiple of double the second number.");
            } else {
                System.out.println("Triple of the first number is NOT a multiple of double the second number.");
            }
        }
}

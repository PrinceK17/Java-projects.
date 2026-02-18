import java.util.Scanner;

public class Circle {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the radius: ");
        int rad = scanner.nextInt();

        double pi = 3.14159;
        int diam = rad * 2;
        double area = pi * rad * rad;
        double circum = 2 * pi * rad;

        System.out.println("This is the diameter: " + diam);
        System.out.println("This is the area "+ area);
        System.out.println("This is the circumference " +  circum);
    }

}

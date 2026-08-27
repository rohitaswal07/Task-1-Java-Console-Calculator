package src;

import java.util.Scanner;

public class javaConsoleCalculator {

    public static double addition(double a, double b) {
        return a + b;
    }

    public static double subtraction(double a, double b) {
        return a - b;
    }

    public static double multiplication(double a, double b) {
        return a * b;
    }

    public static double division(double a, double b) {
        return a / b;
    }

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        System.out.println("----Java Console Calculator----");
        System.out.println();

        while (true) {
            System.out.println("Choose Operation");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.println();

            System.out.print("Enter your Choice: ");
            int choice = sc.nextInt();

            if (choice == 5) {
                System.out.println("Calculator Closed...");
                break;
            }

            if (choice < 1 || choice > 5) {
                System.out.println("Invalid choice! Try Again.");
                continue;
            }

            System.out.print("enter first operand: ");
            double a = sc.nextDouble();

            System.out.print("enter second operand: ");
            double b = sc.nextDouble();
            System.out.println();

            switch (choice) {
                case 1:
                    System.out.println("Result: " + addition(a, b));
                    break;
                case 2:
                    System.out.println("Result: " + subtraction(a, b));
                    break;
                case 3:
                    System.out.println("Result: " + multiplication(a, b));
                    break;

                case 4:
                    if (b == 0) {
                        System.out.println("Cannot Divide by Zero");
                    } else {
                        System.out.println("Result: " + division(a, b));
                        break;


                    }

            }


        }
    }
}
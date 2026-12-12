package gr.aeub.dt.ch5;

import java.util.Scanner;

/**
 * Calculate the power of an int with a method that returns the base raised int a power ,base^power
 * and in the main method the user inserts two ints the base and the power ,then the power method is invoked and then
 * the user gets feedback.
 */
public class PowerApp {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int base = 0;
        int power = 0;
        int result = 0;

        System.out.println("Enter the base and the power:");
        base = scanner.nextInt();
        power = scanner.nextInt();

        if (power < 0) {
            System.out.println("The power should be zero or a positive number.");
        } else {
            result = power(base, power);
            System.out.println("The result is: " + result);
        }

        scanner.close();
    }   // <-- main ends here

    public static int power(int base, int power) {
        int result = 1;

        for (int i = 1; i <= power; i++) {
            result *= base;     // result = result * base
        }
        return result;
    }
}
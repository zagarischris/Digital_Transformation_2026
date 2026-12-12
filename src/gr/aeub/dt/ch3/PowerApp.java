package gr.aeub.dt.ch3;

import java.util.Scanner;

/**
 * The user enters two integers , assume a, b
 * and the program calculates the power of
 * a^b
 */
public class PowerApp {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = 0;
        int b = 0;
        long result = 1;

        System.out.print("Please enter the base (a): ");
        a = in.nextInt();
        System.out.print("Please enter the exponent (b): ");
        b = in.nextInt();

        for (int i = 1; i <= b; i++) {
            result *= a;
        }

        System.out.println(a + "^" + b + " = " + result);
    }
}

package gr.aeub.dt.ch3;

import java.util.Scanner;

/**
 * the user enters an int and the programm
 * calculates and prints the absolue value,
 * which is always positive,for example
 * abs(-3)=3 ,and abs(3)=3
 */
public class AbsApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int num;
        int abs;

        System.out.print("Enter an integer: ");
        num = scanner.nextInt();

        abs = (num >= 0) ? num : -num;

        System.out.println("abs(" + num + ") = " + abs);
    }
}

package gr.aeub.dt.ch5;

/**
 * Demonstrates method overloading in Java.
 * Overloaded methods have the same name but different parameter lists
 * (different number or types of parameters).
 */
public class OverloadApp {

    public static void main(String[] args) {
        System.out.println("add(2, 3) = " + add(2, 3));
        System.out.println("add(2, 3, 4) = " + add(2, 3, 4));
        System.out.println("add(2.5, 3.5) = " + add(2.5, 3.5));
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static double add(double a, double b) {
        return a + b;
    }
}

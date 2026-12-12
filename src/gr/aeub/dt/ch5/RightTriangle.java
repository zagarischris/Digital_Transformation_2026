package gr.aeub.dt.ch5;

import java.util.Scanner;

/**
 * The uer inserts 3 floating point numbers
 * that represent the 3 sides of a triangle and the program decides if
 * the triangle is right.
 *
 * The expresion for deciding is a^2 =b^2+c^2
 */
public class RightTriangle  {
    public static void main(String[] args) {

        //declaration and initialization of variables

        Scanner scanner=new Scanner(System.in);

        double a= 0.0;
        double b=0.0;
        double c=0.0;
        boolean isRight = false;
        final double EPSILON = 0.000005;

        //Data input and binding

        System.out.println("please enter three sides of the triangle");
        a = scanner.nextDouble();
        b= scanner.nextDouble();
        c= scanner.nextDouble();

        //process
        isRight=Math.abs(a*a - b*b - c*c ) <= EPSILON;

        System.out.println("The area of  the triangle is" + (isRight ? "right" : "wrong"));

    }
}

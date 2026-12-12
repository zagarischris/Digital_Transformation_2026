package gr.aeub.dt.ch5;

import java.util.Scanner;

/**
 * just a demo for floating point numbers
 */
public class FloatApp {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        float myFloat = 1.234f;
        double myDouble = 1.234;
        final double PI =3.14;
        double myGrade;
        System.out.println("enter grade 1-10");
        myGrade=scanner.nextDouble();
        System.out.println("Grade"+ myGrade);

        System.out.printf("%d.2f\n",myFloat);
        System.out.printf("%d.3f\n",myDouble);
        System.out.printf("%f\n",PI);

        // +,-,*,/,%
        //DIVISION BY 0 GIVES INFINITY
        //division in floating points give floating point
    }
}

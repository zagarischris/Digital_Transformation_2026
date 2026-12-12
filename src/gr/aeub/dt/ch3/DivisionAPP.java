package gr.aeub.dt.ch3;

import java.util.Scanner;

/**
 * allows user to repeatadly enter two integers in order
 * to perform a division.Should be aware of an
 * exit condition(for instance we exit when numerator is zero)
 * and also be aware that division by zero(if denominator is zero)
 * in noot allowed
 */
public class DivisionAPP {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);

        int numerator;
        int denominator;
        int result=0;

        //process the input,validation,process,output
        while(true){
            System.out.println("Enter the numerator (0 for exit");
            numerator= scanner.nextInt();
            denominator = scanner.nextInt();

            if (numerator==0){
                System.out.println("division by zero not allowed.Try again");
                continue;
            }
            result=numerator/ denominator ;
            System.out.println("Your result is:" + result);
        }

    }
}

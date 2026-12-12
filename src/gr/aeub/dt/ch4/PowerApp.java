package gr.aeub.dt.ch4;

import java.util.Scanner;

/**
 * he user inserts the base and the power and the
 * program calculates and prints the base^power
 * For instance:2^10=1024
 * assume that the input is int.
 */
public class PowerApp {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int base;
        int power;
        int result = 1;
        //GEt the input
        System.out.println("enter the base and power");
         base= scanner.nextInt();
         power = scanner.nextInt();


        //Process
        for (int i =1; i<= power;i++){
            result*=base;

        }
        System.out.printf("%d^%d=%d\n",base, power,result);


    }
}

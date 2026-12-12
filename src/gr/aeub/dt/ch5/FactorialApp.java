package gr.aeub.dt.ch5;

import java.util.Scanner;

/**
 * Calculate the factorial n! with a method.
 */
public class FactorialApp {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        int i= 0;
        int a = 0;

        System.out.println("Enter an integer:");
        i=scanner.nextInt();
        a =facto(i);
        System.out.println("the result is:" + a);

    }

    public static int facto(int n){
        int result = 1;

        for (int i = 1; i<=n; i++){
            result *= i;     //result =result* i
        }
        return result;
    }
}

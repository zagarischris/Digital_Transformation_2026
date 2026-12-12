package gr.aeub.dt.ch3;

import java.util.Scanner;

/** the user enter integer and the programm
 * calculates the sum fro 1 to the number ten
 * the user entered
 */
public class SumApp {

    public static void main(String[] args) {

        // declare and initialize the variables

        Scanner scanner=new Scanner(System.in);
        int sum=0;
        int i=1;
        int n=0;

        //input data
        System.out.println("Please enter a number (int)");
        n=scanner.nextInt();

        //Process the data

        while (i<=n) {
            sum +=i;                       //sum =sum+ i
            i++;
        }
        //Print the result
        System.out.println("The sum is" + sum);
    }
}

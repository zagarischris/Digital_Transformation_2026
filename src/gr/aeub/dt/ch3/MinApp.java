package gr.aeub.dt.ch3;

import java.util.Scanner;

/**
 * the user enters two intgers and the programm calculates the minimoum of 2 integers
 */
public class MinApp {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        int num1;
        int num2;
        int min;

        System.out.println("Enter the first and the second integer");
        num1=scanner.nextInt();
        num2=scanner.nextInt();

        // if num1<num2{
        // min=num2;
        //}else{
        //min=num2;
        //}

        min= num1<num2 ? num1:num2;


    }
}


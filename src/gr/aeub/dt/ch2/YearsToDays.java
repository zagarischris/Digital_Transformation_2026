package gr.aeub.dt.ch2;

import java.util.Scanner;

/**
 * The user inserts their age(assume it is an integer)
 * and the program calculates and returns the age in days format
 * assume that 1 year=365 days .For example ,if the user inserts
 * 20(years) then the output should be 7300 days
 */

public class YearsToDays {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int days = 0;
        int years = 0;

        System.out.println("my age is :");

        years = scanner.nextInt();

        //process the data

        days = years * 365;
        System.out.printf("i'm %d days old",days);


    }
}

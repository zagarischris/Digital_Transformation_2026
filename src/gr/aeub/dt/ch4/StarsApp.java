package gr.aeub.dt.ch4;

import java.util.Scanner;

/**
 * use the for control structure
 * to the followng cases
 *
 */
public class StarsApp {
    public static void main(String[] args) {

        // Print 10 horizontal stars

        for (int i = 1; i <=10 ; i++) {
            System.out.print("*");
        }
        //print 10 vertical stars
        for (int i = 1; i <=10 ; i++) {
            System.out.println("*");
        }

        //Print 10 rows with 10stars in each row
        for (int i = 1; i <=10 ; i++) {
            for (int j = 1; j <=10 ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        //Print stars in an increasing order for 10 rows starting with one .So, one star -1sr row,two stars -seconf row ,etc

        for (int i = 1; i <=10 ; i++) {
            for (int j = 1; j <= i ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        //Print stars in an decreasing order starting for 10 rows .So, one star -1sr row,two stars -seconf row ,etc
        for (int i = 1; i <=10 ; i++) {
            for (int j = 1; j <= 10 ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }


    }
}



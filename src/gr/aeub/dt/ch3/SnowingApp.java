package gr.aeub.dt.ch3;

import java.util.Scanner;

/**
 * The user inserts the temperature ad if is raining and the programm
 * decides if is snowing or nOT .tHE RULE IS THAT IF BOTH THE
 * temp is below zero and is raining then the result is that
 * is snowing
 */
public class SnowingApp {

    public static void main(String[] args) {
        //Declare and initialize the vairables

        Scanner scanner = new Scanner(System.in);
        int temperature= 0;
        boolean isRaining=false ;
        boolean isSnowing=false ;


        // Data input

        System.out.println("Please enter whether it is raining (true/false) :");
      isRaining = scanner.nextBoolean();

      System.out.println("Please enter the temperature:");
      temperature=scanner.nextInt();

      //Process the data

        isSnowing =isRaining && (temperature<0);  //short -circuit

        //print the reuslts

        System.out.println("is snowing?" + isSnowing);


    }
}

package gr.aeub.dt.ch3;

import java.util.Scanner;

/** so the user provides the temperature and
 * programm respodenrs if the temp is below
 * zero or not
 */
public class TemperatureApp {
    public static void main(String[] args) {


        // declare and initialize vairables

        Scanner scanner = new Scanner(System.in);
        int temperature = 0;

        boolean isTemperatureBelowZero = false ;

        //Data input

        System.out.print("Please enter you temperature in Celsius: ");
        temperature = scanner.nextInt();


        //process the data

         isTemperatureBelowZero = temperature < 0;

         //print the results

        System.out.println("The temperature is:" +temperature);

    }
}

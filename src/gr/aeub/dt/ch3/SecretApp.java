package gr.aeub.dt.ch3;

import java.util.Scanner;

/**
 * The users enter int numbers in order
 * to guess the secret number
 */
public class SecretApp {

    public static void main(String[] args) {

        //Declaration and initialazation of the vairables
        Scanner scanner=new Scanner(System.in);
        final int SECRET = 17;
        int guess;


        // input -Get the input
        System.out.println("Please enter your guess");
        guess  = scanner.nextInt();


        //process the inout data
        if (guess == SECRET){
            System.out.println("You guessed the secret!");
        } else {
            System.out.println("You guessed the wrong guess!");
        }
        System.out.println("Thanks for playing!");

    }
}

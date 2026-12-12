package gr.aeub.dt.ch3;

import java.util.Scanner;

/**
 * The user repeatedly tries to find the secret
 * and the loop stops when finnaly the user finds the secret
 *
 */
public class SecretWithWhile {
    public static void main(String[] args) {
//declare the vairables
        Scanner scanner =new Scanner(System.in);
        final int SECRET=12;
        int guess;

        //
        while(true){
            System.out.println("enter your guess: ");
            guess = scanner.nextInt();
            if (guess!=SECRET) {
                System.out.println("wrong guess,try again");
                continue;
            }
            System.out.println("Conragts you guessed correclty");
            break;

        }
        System.out.println("Thanks for playing");
    }
}

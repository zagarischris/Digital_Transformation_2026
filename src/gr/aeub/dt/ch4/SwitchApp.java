package gr.aeub.dt.ch4;

import java.util.Scanner;

/**
 * we present to the user a menu and we
 * ask the user to select an option and based on user's
 * option we provide a feedback
 *
 */
public class SwitchApp {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int choice;
        final int EXIT = 5;

        do {
            System.out.println("select on of the following options:");
            System.out.println("1.profile view");
            System.out.println("2. profile edit");
            System.out.println("3.settings");
            System.out.println("4.help/support");
            System.out.println("5.exit");

            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Profile view");
                    break;
                case 2:
                    System.out.println("profile edit");
                    break;
                case 3:
                    System.out.println("settings");
                    break;
                case 4:
                    System.out.println("help/support");
                    break;
                case 5:
                    System.out.println("Exit");
                    break;
                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != EXIT);
        // Arrow Syntax,no break needed
        switch (choice) {
            case 1 -> System.out.println("Profile view");
            case 2 -> System.out.println("Profile edit");
            case 3 -> System.out.println("settings");
            case 4 -> System.out.println("help/support");
            case 5 -> System.out.println("exit");
            default -> System.out.println("incalid choice");

        }

    }
}

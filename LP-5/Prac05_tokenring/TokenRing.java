import java.util.*;

/*
=========================================================
TOKEN RING ALGORITHM
=========================================================

Concept:
- Processes are connected in ring structure
- Only process having token can enter
  Critical Section
- Token circulates continuously in ring

Used for:
- Mutual Exclusion
- Distributed Systems
- Process Synchronization

=========================================================
*/

public class TokenRing {

    /*
    Compile:
    javac TokenRing.java

    Run:
    java TokenRing
    */

    public static void main(String[] args) {

        /*
        Scanner object for user input
        */

        Scanner sc = new Scanner(System.in);

        /*
        Input total number of processes
        */

        System.out.print(
                "Enter number of processes: ");

        int n = sc.nextInt();

        /*
        Input initial token holder

        Token means permission to enter
        Critical Section
        */

        System.out.print(
                "Enter process holding token initially (0 to "
                        + (n - 1)
                        + "): ");

        int token = sc.nextInt();

        int choice;

        /*
        Repeat until user stops
        */

        do {

            /*
            Input requesting process
            */

            System.out.print(
                    "\nEnter process requesting critical section: ");

            int req = sc.nextInt();

            System.out.println("\nToken passing:");

            /*
            Pass token until it reaches
            requesting process
            */

            while (token != req) {

                /*
                Display token movement
                */

                System.out.println(

                        "Token passed from process "
                                + token
                                + " to process "
                                + ((token + 1) % n));

                /*
                Move token to next process

                % n creates circular ring
                */

                token = (token + 1) % n;
            }

            /*
            Critical Section

            Only token holder can enter
            */

            System.out.println(

                    "\nProcess "
                            + req
                            + " enters Critical Section");

            /*
            Process completes execution
            */

            System.out.println(

                    "Process "
                            + req
                            + " exits Critical Section");

            /*
            Pass token to next process
            */

            token = (token + 1) % n;

            /*
            Ask user whether to continue
            */

            System.out.print(
                    "\nDo you want to continue? (1/0): ");

            choice = sc.nextInt();

        } while (choice == 1);

        /*
        Close scanner
        */

        sc.close();
    }
}
import java.util.*;

/*
=========================================================
BERKELEY CLOCK SYNCHRONIZATION ALGORITHM
=========================================================

Concept:
- Multiple systems (nodes) have different times
- Server calculates average time
- Each node adjusts its clock
- Final goal: synchronization

Example:

Node1 = 10
Node2 = 12
Node3 = 14

Average = (10 + 12 + 14) / 3
        = 12

Adjustments:
Node1 -> +2
Node2 -> 0
Node3 -> -2

=========================================================
*/

public class Berkeley {

    /*
    Compile:
    javac Berkeley.java

    Run:
    java Berkeley
    */

    public static void main(String[] args) {

        /*
        Scanner object for user input
        */

        Scanner sc = new Scanner(System.in);

        /*
        Input number of nodes
        */

        System.out.print("Enter number of nodes: ");

        int n = sc.nextInt();

        /*
        Array to store time of each node
        */

        int[] time = new int[n];

        /*
        Variable to store total sum
        */

        int sum = 0;

        /*
        Input time of each node
        */

        for (int i = 0; i < n; i++) {

            System.out.print(
                    "Enter time for node "
                            + (i + 1)
                            + ": ");

            time[i] = sc.nextInt();

            /*
            Add node time to total sum
            */

            sum += time[i];
        }

        /*
        Calculate average time

        Formula:
        average = total sum / total nodes
        */

        int avg = sum / n;

        System.out.println(
                "\nAverage Time: " + avg);

        /*
        Calculate adjustment for each node

        adjustment = average - node time

        Positive:
        Increase clock

        Negative:
        Decrease clock
        */

        for (int i = 0; i < n; i++) {

            int adjustment =
                    avg - time[i];

            System.out.println(

                    "Node "
                            + (i + 1)
                            + " adjustment: "
                            + adjustment);
        }

        /*
        Close scanner
        */

        sc.close();
    }
}
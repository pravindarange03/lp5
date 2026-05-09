import java.util.*;

/*
=========================================================
ELECTION ALGORITHMS IN DISTRIBUTED SYSTEMS
=========================================================

This program demonstrates:

1. Bully Algorithm
2. Ring Algorithm

Purpose:
- Elect a new coordinator/leader
- Used when current leader fails

=========================================================
*/

public class Election {

    /*
    Compile:
    javac Election.java

    Run:
    java Election
    */

    // =====================================================
    // BULLY ALGORITHM
    // =====================================================

    /*
    In Bully Algorithm:
    - Process with highest ID becomes leader
    - Failed process is removed
    */

    static void bully(int n,
                      int[] processes,
                      int failed) {

        System.out.println(
                "\n--- Bully Algorithm ---");

        /*
        Display failed process
        */

        System.out.println(
                "Process "
                        + failed
                        + " failed!");

        /*
        Variable to store highest active process ID
        */

        int max = -1;

        /*
        Find highest active process
        */

        for (int i = 0; i < n; i++) {

            /*
            Ignore failed process
            */

            if (processes[i] != failed) {

                /*
                Find maximum process ID
                */

                if (processes[i] > max) {

                    max = processes[i];
                }
            }
        }

        /*
        Highest process becomes leader
        */

        System.out.println(

                "New Leader elected: Process "
                        + max);
    }

    // =====================================================
    // RING ALGORITHM
    // =====================================================

    /*
    In Ring Algorithm:
    - Processes are connected in ring
    - Election message circulates in ring
    - Highest process ID becomes leader
    */

    static void ring(int n,
                     int[] processes,
                     int start) {

        System.out.println(
                "\n--- Ring Algorithm ---");

        /*
        Store active processes
        */

        List<Integer> active =
                new ArrayList<>();

        /*
        Add all processes to list
        */

        for (int i = 0; i < n; i++) {

            active.add(processes[i]);
        }

        /*
        Display message passing
        */

        System.out.println(
                "Election message passing:");

        /*
        Ring traversal from starting process
        */

        for (int i = start; i < n; i++) {

            System.out.print(
                    processes[i] + " -> ");
        }

        /*
        Continue circular ring
        */

        for (int i = 0; i < start; i++) {

            System.out.print(
                    processes[i] + " -> ");
        }

        /*
        Highest process ID becomes leader
        */

        int leader =
                Collections.max(active);

        System.out.println(

                "\nLeader elected: Process "
                        + leader);
    }

    // =====================================================
    // MAIN METHOD
    // =====================================================

    public static void main(String[] args) {

        /*
        Scanner for user input
        */

        Scanner sc = new Scanner(System.in);

        /*
        Input number of processes
        */

        System.out.print(
                "Enter number of processes: ");

        int n = sc.nextInt();

        /*
        Array to store process IDs
        */

        int[] processes = new int[n];

        /*
        Input process IDs
        */

        System.out.println(
                "Enter process IDs:");

        for (int i = 0; i < n; i++) {

            processes[i] = sc.nextInt();
        }

        /*
        Input failed process
        */

        System.out.print(
                "Enter failed process ID: ");

        int failed = sc.nextInt();

        /*
        Execute Bully Algorithm
        */

        bully(n, processes, failed);

        /*
        Input starting process for Ring
        */

        System.out.print(
                "\nEnter starting process for Ring: ");

        int start = sc.nextInt();

        /*
        Execute Ring Algorithm
        */

        ring(n, processes, start);

        /*
        Close scanner
        */

        sc.close();
    }
}
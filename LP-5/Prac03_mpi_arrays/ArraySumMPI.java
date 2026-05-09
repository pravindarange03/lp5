 /*
=========================================================
ARRAY SUM USING MPI CONCEPT (SIMULATION)
=========================================================

This program demonstrates the concept of MPI
(Message Passing Interface) using normal Java loops.

It DOES NOT use real MPI library.

Concept:
- Array is divided among multiple processes
- Each process calculates local sum
- All local sums are added to get final sum

Example:

Array = {1,2,3,4,5,6,7,8}

Processes = 4

Process 0 -> 1,2 -> sum = 3
Process 1 -> 3,4 -> sum = 7
Process 2 -> 5,6 -> sum = 11
Process 3 -> 7,8 -> sum = 15

Final Sum = 36

=========================================================
*/

public class ArraySumMPI {

    /*
    Compile:
    javac ArraySumMPI.java

    Run:
    java ArraySumMPI
    */

    public static void main(String[] args) {

        /*
        Array elements
        */

        int[] data = {1,2,3,4,5,6,7,8};

        /*
        Number of virtual processes

        We are simulating 4 processes
        */

        int numberOfProcesses = 4;

        /*
        Number of elements handled
        by each process

        Formula:
        total elements / total processes

        8 / 4 = 2
        */

        int elementsPerProcess =
                data.length / numberOfProcesses;

        /*
        Stores final total sum
        */

        int totalSum = 0;

        /*
        Loop through all processes

        rank = process ID

        Process IDs:
        0,1,2,3
        */

        for(int rank = 0;
            rank < numberOfProcesses;
            rank++) {

            /*
            Calculate starting index

            rank 0 -> start = 0
            rank 1 -> start = 2
            rank 2 -> start = 4
            rank 3 -> start = 6
            */

            int start = rank * elementsPerProcess;

            /*
            Calculate ending index
            */

            int end = start + elementsPerProcess;

            /*
            Local sum for current process
            */

            int localSum = 0;

            /*
            Calculate local sum
            */

            for(int i = start; i < end; i++) {

                localSum += data[i];
            }

            /*
            Print local sum
            */

            System.out.println(
                    "Process " + rank +
                    " calculated local sum = "
                    + localSum);

            /*
            Add local sum to final total
            */

            totalSum += localSum;
        }

        /*
        Print final sum
        */

        System.out.println(
                "Total Sum = " + totalSum);
    }
}
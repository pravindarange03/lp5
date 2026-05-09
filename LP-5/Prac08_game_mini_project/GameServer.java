import java.io.*;
import java.net.*;
import java.util.*;

/*
=========================================================
GAME SERVER
=========================================================

This server:
1. Generates random number
2. Accepts multiple clients
3. Receives guesses
4. Sends responses

=========================================================
*/

public class GameServer {

    /*
    Random number between 1-100
    */

    static int number =
            new Random().nextInt(100) + 1;

    /*
    Indicates whether game is won
    */

    static boolean gameWon = false;

    public static void main(String[] args)
            throws Exception {

        /*
        Create server socket on port 5000
        */

        ServerSocket serverSocket =
                new ServerSocket(5000);

        System.out.println(
                "Game Server Started...");

        /*
        Infinite loop to accept clients
        */

        while (true) {

            /*
            Accept client connection
            */

            Socket socket =
                    serverSocket.accept();

            /*
            Create separate thread
            for each client
            */

            new ClientHandler(socket).start();
        }
    }

    /*
    Thread class for handling clients
    */

    static class ClientHandler extends Thread {

        Socket socket;

        /*
        Constructor
        */

        ClientHandler(Socket socket) {

            this.socket = socket;
        }

        /*
        Thread execution starts here
        */

        public void run() {

            try {

                /*
                Input stream from client
                */

                BufferedReader in =
                        new BufferedReader(

                                new InputStreamReader(
                                        socket.getInputStream()));

                /*
                Output stream to client
                */

                PrintWriter out =
                        new PrintWriter(
                                socket.getOutputStream(),
                                true);

                /*
                Welcome message
                */

                out.println(
                        "Welcome! Guess number between 1-100");

                /*
                Continue until someone wins
                */

                while (!gameWon) {

                    /*
                    Read client guess
                    */

                    int guess =
                            Integer.parseInt(
                                    in.readLine());

                    /*
                    Correct guess
                    */

                    if (guess == number) {

                        out.println(
                                "Correct! You Win!");

                        System.out.println(
                                "Game Won!");

                        gameWon = true;
                    }

                    /*
                    Guess too low
                    */

                    else if (guess < number) {

                        out.println("Too Low");
                    }

                    /*
                    Guess too high
                    */

                    else {

                        out.println("Too High");
                    }
                }

                /*
                Close client socket
                */

                socket.close();

            } catch (Exception e) {

                e.printStackTrace();
            }
        }
    }
}
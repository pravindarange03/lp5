import java.io.*;
import java.net.*;
import java.util.*;

/*
=========================================================
GAME CLIENT
=========================================================

This client:
1. Connects to server
2. Sends guesses
3. Receives responses

=========================================================
*/

public class GameClient {

    public static void main(String[] args) {

        try {

            /*
            Connect to server
            */

            Socket socket =
                    new Socket("localhost", 5000);

            /*
            Input stream from server
            */

            BufferedReader in =
                    new BufferedReader(

                            new InputStreamReader(
                                    socket.getInputStream()));

            /*
            Output stream to server
            */

            PrintWriter out =
                    new PrintWriter(
                            socket.getOutputStream(),
                            true);

            /*
            Scanner for user input
            */

            Scanner sc = new Scanner(System.in);

            /*
            Display welcome message
            */

            System.out.println(in.readLine());

            /*
            Infinite guessing loop
            */

            while (true) {

                /*
                Take user guess
                */

                System.out.print(
                        "Enter your guess: ");

                int guess = sc.nextInt();

                /*
                Send guess to server
                */

                out.println(guess);

                /*
                Read server response
                */

                String response =
                        in.readLine();

                /*
                Display response
                */

                System.out.println(response);

                /*
                Stop if player wins
                */

                if (response.contains("Win")) {

                    break;
                }
            }

            /*
            Close socket
            */

            socket.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
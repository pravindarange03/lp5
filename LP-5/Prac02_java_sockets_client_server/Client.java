import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

/*
========================================================
CLIENT PROGRAM
========================================================

This program:
1. Connects to server
2. Sends messages to server
3. Receives responses from server

========================================================
*/

public class Client {

    public static void main(String[] args) {

        try {

            /*
            Connect to server

            localhost -> same computer
            5002 -> port number
            */

            Socket socket =
                    new Socket("localhost", 5002);

            System.out.println("Connected to Server");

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

            String message;

            /*
            Infinite loop for communication
            */

            while (true) {

                /*
                Take input from user
                */

                System.out.print("Enter Message: ");

                message = sc.nextLine();

                /*
                Send message to server
                */

                out.println(message);

                /*
                Exit condition
                */

                if (message.equalsIgnoreCase("Exit")) {

                    break;
                }

                /*
                Read response from server
                */

                String response = in.readLine();

                /*
                Print server response
                */

                System.out.println(response);
            }

            /*
            Close resources
            */

            sc.close();
            socket.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
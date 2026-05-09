import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/*
========================================================
SERVER PROGRAM
========================================================

This program:
1. Creates server socket
2. Waits for client connection
3. Receives messages from client
4. Sends response back to client

========================================================
*/

public class Server {

    public static void main(String[] args) {

        try {

            /*
            Create ServerSocket

            Port Number:
            5002

            Server waits on this port
            */

            ServerSocket serverSocket =
                    new ServerSocket(5002);

            System.out.println("Server Started...");
            System.out.println("Waiting for client...");

            /*
            accept()

            Waits until client connects
            */

            Socket socket = serverSocket.accept();

            System.out.println("Client Connected");

            /*
            Input stream

            Used to receive data from client
            */

            BufferedReader in =
                    new BufferedReader(
                            new InputStreamReader(
                                    socket.getInputStream()));

            /*
            Output stream

            Used to send data to client
            */

            PrintWriter out =
                    new PrintWriter(
                            socket.getOutputStream(),
                            true);

            String message;

            /*
            Infinite loop for continuous communication
            */

            while (true) {

                /*
                Read message from client
                */

                message = in.readLine();

                /*
                If client disconnects
                */

                if (message == null) {

                    break;
                }

                /*
                Exit condition
                */

                if (message.equalsIgnoreCase("Exit")) {

                    System.out.println("Client disconnected");
                    break;
                }

                /*
                Print client message
                */

                System.out.println("Client: " + message);

                /*
                Send response back to client
                */

                out.println("Server Received: " + message);
            }

            /*
            Close all resources
            */

            socket.close();
            serverSocket.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}

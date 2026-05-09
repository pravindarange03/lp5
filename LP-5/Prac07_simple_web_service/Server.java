import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

/*
=========================================================
JAVA WEB SERVICE SERVER
=========================================================

This program:
1. Creates HTTP server
2. Listens on port 8000
3. Handles requests
4. Sends response to browser/client

URL:
http://localhost:8000/hello

=========================================================
*/

public class Server {

    public static void main(String[] args) throws Exception {

        /*
        Create HTTP server

        Port Number:
        8000

        InetSocketAddress specifies:
        - IP address
        - Port number
        */

        HttpServer server =
                HttpServer.create(
                        new InetSocketAddress(8000),
                        0);

        /*
        Create URL endpoint

        "/hello" is endpoint/path

        When browser visits:
        http://localhost:8000/hello

        HelloHandler will execute
        */

        server.createContext(
                "/hello",
                new HelloHandler());

        /*
        Default executor

        Handles requests automatically
        */

        server.setExecutor(null);

        /*
        Display server message
        */

        System.out.println(
                "Server started at http://localhost:8000/hello");

        /*
        Start server
        */

        server.start();
    }

    /*
    Handler class

    Handles incoming HTTP requests
    */

    static class HelloHandler
            implements HttpHandler {

        /*
        handle() executes whenever
        client accesses endpoint
        */

        public void handle(
                HttpExchange exchange)
                throws IOException {

            /*
            Response sent to browser
            */

            String response =
                    "Hello from Web Service!";

            /*
            Send HTTP response headers

            200 = success status code
            response.length() = response size
            */

            exchange.sendResponseHeaders(
                    200,
                    response.length());

            /*
            Output stream sends data
            to browser/client
            */

            OutputStream os =
                    exchange.getResponseBody();

            /*
            Write response bytes
            */

            os.write(response.getBytes());

            /*
            Close output stream
            */

            os.close();
        }
    }
}
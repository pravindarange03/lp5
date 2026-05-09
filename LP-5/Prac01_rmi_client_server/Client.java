import java.rmi.Naming;

// Client program
public class Client {

    public static void main(String[] args) {

        try {

            /*
             Lookup searches for remote object
             from RMI registry
            */

            MyRemote stub =
                    (MyRemote) Naming.lookup("rmi://localhost/MyService");

            // Call remote method
            String response = stub.sayHello();

            // Print server response
            System.out.println("Server says: " + response);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
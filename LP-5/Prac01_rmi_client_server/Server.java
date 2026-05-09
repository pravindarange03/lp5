import java.rmi.Naming;

// Server program
public class Server {

    public static void main(String[] args) {

        try {

            // Create object of implementation class
            MyRemoteImpl obj = new MyRemoteImpl();

            /*
             Register object with RMI registry

             localhost  -> same computer
             MyService  -> service name
            */

            Naming.rebind("rmi://localhost/MyService", obj);

            System.out.println("RMI Server is running...");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
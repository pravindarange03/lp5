import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

// This class implements the remote interface
public class MyRemoteImpl extends UnicastRemoteObject implements MyRemote {

    // Constructor
    // Must throw RemoteException
    protected MyRemoteImpl() throws RemoteException {
        super();
    }

    // Implementation of remote method
    public String sayHello() throws RemoteException {

        // Server sends this message to client
        return "Hello from RMI Server!";
    }
}
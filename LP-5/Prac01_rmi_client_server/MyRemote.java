import java.rmi.Remote;
import java.rmi.RemoteException;

// Remote interface
// All remote methods must:
// 1. Extend Remote interface
// 2. Throw RemoteException

public interface MyRemote extends Remote {

    // Remote method declaration
    String sayHello() throws RemoteException;
}
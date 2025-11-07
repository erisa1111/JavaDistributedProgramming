package Detyra2;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface GradeFromServerInterface extends Remote { 
	// this method is in interface like a blueprint that the server will use  whenm
	//it implements this interface
    public double getGrade(String name) throws RemoteException;
}

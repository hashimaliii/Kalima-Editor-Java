package Common;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface iBO extends iKalimaEditorBO, Remote {

	public boolean registerClient(iPLFacade client) throws RemoteException;
	public void notify(String text) throws RemoteException;
	public void notifyImportProgress(int progress) throws RemoteException;
}

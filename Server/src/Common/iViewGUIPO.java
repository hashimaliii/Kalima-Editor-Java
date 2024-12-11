package Common;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface iViewGUIPO extends Remote {
	void initializeComponents() throws RemoteException ;
	void setupUI() throws RemoteException ;
	void addActionListeners() throws RemoteException ;
	void createFile() throws RemoteException ;
	void importFile() throws RemoteException ;
	void saveFile() throws RemoteException ;
	void searchWord() throws RemoteException ;
	void deleteFile() throws RemoteException ;
	void openFileList() throws RemoteException ;
	void openTransliteration() throws RemoteException ;
	void viewNextPage() throws RemoteException ;
	void viewPrevPage() throws RemoteException ;
	void showMessage(String message) throws RemoteException ;
	void notifyImportProgress(int progress) throws RemoteException ;
}

package PL;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

import Common.iPLFacade;
import Common.iViewGUIPO;

public class PLFacade extends UnicastRemoteObject implements iPLFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1838882040991601147L;
	iViewGUIPO viewGUIPO;
	
	public PLFacade(iViewGUIPO viewGUIPO) throws RemoteException {
		this.viewGUIPO = viewGUIPO;
	}
	
	@Override
	public void initializeComponents() throws RemoteException {
		viewGUIPO.initializeComponents();
	}

	@Override
	public void setupUI() throws RemoteException {
		viewGUIPO.setupUI();
	}

	@Override
	public void addActionListeners() throws RemoteException {
		viewGUIPO.addActionListeners();
	}

	@Override
	public void createFile() throws RemoteException {
		viewGUIPO.createFile();
	}

	@Override
	public void importFile() throws RemoteException {
		viewGUIPO.importFile();
	}

	@Override
	public void saveFile() throws RemoteException {
		viewGUIPO.saveFile();
	}

	@Override
	public void searchWord() throws RemoteException {
		viewGUIPO.searchWord();
	}

	@Override
	public void deleteFile() throws RemoteException {
		viewGUIPO.deleteFile();
	}

	@Override
	public void openFileList() throws RemoteException {
		viewGUIPO.openFileList();
	}

	@Override
	public void openTransliteration() throws RemoteException {
		viewGUIPO.openTransliteration();
	}

	@Override
	public void viewNextPage() throws RemoteException {
		viewGUIPO.openTransliteration();
	}

	@Override
	public void viewPrevPage() throws RemoteException {
		viewGUIPO.viewPrevPage();
	}

	@Override
	public void showMessage(String message) throws RemoteException {
		viewGUIPO.showMessage(message);
	}

	@Override
	public void notifyImportProgress(int progress) throws RemoteException {
		viewGUIPO.notifyImportProgress(progress);
	}

}

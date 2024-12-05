package PL;

public class PLFacade implements iPLFacade {

	iViewGUIPO viewGUIPO;

	public PLFacade(iViewGUIPO viewGUIPO) {
		this.viewGUIPO = viewGUIPO;
	}

	@Override
	public void initializeComponents() {
		viewGUIPO.initializeComponents();
	}

	@Override
	public void setupUI() {
		viewGUIPO.setupUI();
	}

	@Override
	public void addActionListeners() {
		viewGUIPO.addActionListeners();
	}

	@Override
	public void createFile() {
		viewGUIPO.createFile();
	}

	@Override
	public void importFile() {
		viewGUIPO.importFile();
	}

	@Override
	public void saveFile() {
		viewGUIPO.saveFile();
	}

	@Override
	public void searchWord() {
		viewGUIPO.searchWord();
	}

	@Override
	public void deleteFile() {
		viewGUIPO.deleteFile();
	}

	@Override
	public void openFileList() {
		viewGUIPO.openFileList();
	}

	@Override
	public void openTransliteration() {
		viewGUIPO.openTransliteration();
	}

	@Override
	public void viewNextPage() {
		viewGUIPO.openTransliteration();
	}

	@Override
	public void viewPrevPage() {
		viewGUIPO.viewPrevPage();
	}

	@Override
	public void showMessage(String message) {
		viewGUIPO.showMessage(message);
	}

}

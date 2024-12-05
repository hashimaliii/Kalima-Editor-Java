package PL;

public interface iViewGUIPO {
	void initializeComponents();

	void setupUI();

	void addActionListeners();

	void createFile();

	void importFile();

	void saveFile();

	void searchWord();

	void deleteFile();

	void openFileList();

	void openTransliteration();

	void viewNextPage();

	void viewPrevPage();

	void showMessage(String message);
}

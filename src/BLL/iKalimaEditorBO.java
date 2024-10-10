package BLL;

public interface iKalimaEditorBO {

	public boolean createFile(String nameOfFile, String content);
	public boolean updateFile(int id, String nameOfFile, String content);
	public boolean deleteFile(int id);
}

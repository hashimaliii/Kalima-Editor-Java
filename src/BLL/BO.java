package BLL;

import java.util.List;

import DTO.FileDTO;

public class BO implements iBO {
	
	iKalimaEditorBO kalimaEditorBO;
	
	public BO (iKalimaEditorBO kalimaEditorBO) {
		this.kalimaEditorBO = kalimaEditorBO;
	}

	@Override
	public boolean createFile(String nameOfFile, String content) {
		return kalimaEditorBO.createFile(nameOfFile, content);
	}

	@Override
	public boolean updateFile(int file_id, int page_number, String nameOfFile, String content) {
		return kalimaEditorBO.updateFile(file_id, page_number, nameOfFile, content);
	}

	@Override
	public boolean deleteFile(int id) {
		return kalimaEditorBO.deleteFile(id);
	}

	@Override
	public boolean importFiles() {
		return kalimaEditorBO.importFiles();
	}

	@Override
	public List<FileDTO> getFiles() {
		return kalimaEditorBO.getFiles();
	}

	@Override
	public FileDTO getFile(int id) {
		return kalimaEditorBO.getFile(id);
	}
}

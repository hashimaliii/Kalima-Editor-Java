package Common;

import java.io.Serializable;

public class PageDTO implements Serializable {

	private int id; // Table ID / Primary Key
	private int file_id; // File ID / Foreign Key
	private int page_number; // page number of file
	private String content; // Content of File
	private TransliteratedPageDTO tPage; // Transliteration of this page
	
	public PageDTO(int id, int file_id, int page_number, String content, TransliteratedPageDTO tPage) {
		
		this.setId(id);
		this.setFile_id(file_id);
		this.setPage_number(page_number);
		this.setContent(content);
		this.settPage(tPage);
	}

	public PageDTO(int page_number, String content, TransliteratedPageDTO tPage) {
		
		this.setId(-1);
		this.setFile_id(-1);
		this.setPage_number(page_number);
		this.setContent(content);
		this.settPage(tPage);
	}
	
	public PageDTO(int page_number, String content) {

		this.setId(-1);
		this.setFile_id(-1);
		this.setPage_number(page_number);
		this.setContent(content);
		this.settPage(null);
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getFile_id() {
		return file_id;
	}
	public void setFile_id(int file_id) {
		this.file_id = file_id;
	}
	public int getPage_number() {
		return page_number;
	}
	public void setPage_number(int page_number) {
		this.page_number = page_number;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public TransliteratedPageDTO gettPage() {
		return tPage;
	}
	public void settPage(TransliteratedPageDTO tPage) {
		this.tPage = tPage;
	}
}
package Common;

import java.io.Serializable;

public class TransliteratedPageDTO implements Serializable{

	int id; // Table ID / Primary Key
	int page_id; // Page ID / Foreign Key
	String content; // Content of File
	
	public TransliteratedPageDTO(int transliteratePage_id, int page_id, String tContent) {
		this.setId(transliteratePage_id);
		this.setPage_id(page_id);
		this.setContent(tContent);
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getPage_id() {
		return page_id;
	}
	public void setPage_id(int file_id) {
		this.page_id = file_id;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
}

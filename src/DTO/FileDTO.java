package DTO;

public class FileDTO {
	int id; // Table ID/ Primary Key
	String name; // FileName
	String hash; // File Hash
	String content; // File Content
	
	public FileDTO(String name, String content) {
		this.setName(name);
		this.setContent(content);
	}
	
	public FileDTO(int id, String name, String hash, String content) {
		this.setId(id);
		this.setName(name);
		this.setHash(hash);
		this.setContent(content);
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getHash() {
		return hash;
	}

	public void setHash(String hash) {
		this.hash = hash;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}
}

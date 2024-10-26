package DTO;

public class FileDTO {
	
	int id; // Table ID / Primary Key
	String name; // FileName
	String hash; // File Hash
	String content; // File Content
	String createdDate; // File Creation Date
	String modifiedDate; // File Latest Modified Date

	public FileDTO(String name, String content) {
		this.setName(name);
		this.setContent(content);
		this.setCreatedDate(null);
		this.setModifiedDate(null);
	}
	
	public FileDTO(int id, String name, String hash, String content) {
		this.setId(id);
		this.setName(name);
		this.setHash(hash);
		this.setContent(content);
		this.setCreatedDate(null);
		this.setModifiedDate(null);
	}
	
	public FileDTO(String name, String content, String createdDate, String modifiedDate) {
		this.setName(name);
		this.setContent(content);
		this.setCreatedDate(createdDate);
		this.setModifiedDate(modifiedDate);
	}
	
	public FileDTO(int id, String name, String content, String hash, String createdDate, String modifiedDate) {
		this.setName(name);
		this.setContent(content);
		this.setHash(hash);
		this.setCreatedDate(createdDate);
		this.setModifiedDate(modifiedDate);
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
	
	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}
}

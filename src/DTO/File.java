package DTO;

public class File {
	int id;
	String name;
	String hash;
	String content;
	
	public File(int id, String name, String hash, String content) {
		this.id = id;
		this.name = name;
		this.hash = hash;
		this.content = content;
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

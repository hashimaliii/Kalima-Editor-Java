package DTO;

import java.io.Serializable;
import java.util.List;

import DAL.Pagination;

public class FileDTO implements Serializable {

	int id; // Table ID / Primary Key
	String name; // FileName
	String hash; // File Hash
	String createdDate; // File Creation Date
	String modifiedDate; // File Latest Modified Date

	List<PageDTO> pages;

	public FileDTO(String name, String content) {
		this.setName(name);
		this.setCreatedDate(null);
		this.setModifiedDate(null);
		this.setPages(Pagination.paginateText(content));
	}

	public FileDTO(int id, String name, String hash, String content) {
		this.setId(id);
		this.setName(name);
		this.setHash(hash);
		this.setCreatedDate(null);
		this.setModifiedDate(null);
		this.setPages(Pagination.paginateText(content));
	}

	public FileDTO(String name, String content, String createdDate, String modifiedDate) {
		this.setName(name);
		this.setCreatedDate(createdDate);
		this.setModifiedDate(modifiedDate);
		this.setPages(Pagination.paginateText(content));
	}

	public FileDTO(int id, String name, String content, String hash, String createdDate, String modifiedDate) {
		this.setId(id);
		this.setName(name);
		this.setHash(hash);
		this.setCreatedDate(createdDate);
		this.setModifiedDate(modifiedDate);
		this.setPages(Pagination.paginateText(content));
	}

	public FileDTO(int id, String name, List<PageDTO> pages, String hash, String createdDate, String modifiedDate) {
		this.setId(id);
		this.setName(name);
		this.setHash(hash);
		this.setCreatedDate(createdDate);
		this.setModifiedDate(modifiedDate);
		this.setPages(pages);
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

	public List<PageDTO> getPages() {
		return pages;
	}

	public void setPages(List<PageDTO> pages) {
		this.pages = pages;
	}

	public String getContent() {

		String content = "";
		for (int i = 0; i < pages.size(); i++) {
			content += pages.get(i).getContent();
		}

		return content;
	}
}

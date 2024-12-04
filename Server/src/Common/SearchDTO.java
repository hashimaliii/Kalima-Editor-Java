package Common;

import java.io.Serializable;

public class SearchDTO implements Serializable {

	private int id;
	private String name;
	private int pageNo;
	private String prefixPostfix;
	
	public SearchDTO(int id, String name, int pageNo, String prefixPostfix) {
		this.setid(id);
		this.setname(name);
		this.setPageNo(pageNo);
		this.setPrefixPostfix(prefixPostfix);
	}

	public int getid() {
		return id;
	}

	public void setid(int id) {
		this.id = id;
	}

	public String getname() {
		return name;
	}

	public void setname(String name) {
		this.name = name;
	}

	public int getPageNo() {
		return pageNo;
	}

	public void setPageNo(int pageNo) {
		this.pageNo = pageNo;
	}

	public String getPrefixPostfix() {
		return prefixPostfix;
	}

	public void setPrefixPostfix(String prefixPostfix) {
		this.prefixPostfix = prefixPostfix;
	}

}

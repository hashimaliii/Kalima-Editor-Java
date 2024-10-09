package PL;

import BLL.iKalimaEditorBO;

public class ViewGUIPO implements iViewGUIPO {
	iKalimaEditorBO kalimaEditorBO;
	
	public ViewGUIPO(iKalimaEditorBO kalimaEditorBO) {
		this.kalimaEditorBO = kalimaEditorBO;
	}
}

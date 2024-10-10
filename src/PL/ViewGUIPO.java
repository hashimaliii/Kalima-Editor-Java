package PL;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;

import BLL.iKalimaEditorBO;
import DTO.FileDTO;

public class ViewGUIPO implements iViewGUIPO {
	iKalimaEditorBO kalimaEditorBO;

	JFrame frame;
	JButton createFileButton, importFileButton, saveFileButton, deleteFileButton;

	public ViewGUIPO(iKalimaEditorBO kalimaEditorBO) {
		this.kalimaEditorBO = kalimaEditorBO;

		createFileButton = new JButton("Create New File");
		importFileButton = new JButton("Import File");
		saveFileButton = new JButton("Save File");
		deleteFileButton = new JButton("Delete File");
		frame = new JFrame("Kalima Editor");

		createFileButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String nameOfFile = "";
				String content = "";
				boolean result = kalimaEditorBO.createFile(nameOfFile, content);
			}
		});

		importFileButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				List<FileDTO> files = BrowseFiles.browseFiles();
				
				for (FileDTO file: files) {

					String nameOfFile = file.getName();
					String content = file.getContent();
					boolean result = kalimaEditorBO.createFile(nameOfFile, content);
				}
			}
		});

		saveFileButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				int id = 9;
				String nameOfFile = "new file";
				String content = "  ";
				boolean result = kalimaEditorBO.updateFile(id, nameOfFile, content);
			}
		});

		deleteFileButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				int id = 9;
				boolean result = kalimaEditorBO.deleteFile(id);
			}
		});

		frame.add(createFileButton);
		frame.add(importFileButton);
		frame.add(saveFileButton);
		frame.add(deleteFileButton);

		frame.setLayout(new FlowLayout());
		frame.setSize(800, 800);
		frame.setVisible(true);
	}
}

package PL;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFileChooser;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import DTO.FileDTO;

public class BrowseFiles {

	private static final Logger logger = LogManager.getLogger(BrowseFiles.class);
	
	public static List<FileDTO> browseFiles() {
		JFileChooser fileChooser = new JFileChooser();

		fileChooser.setCurrentDirectory(new File("D:\\"));
		System.out.println("Hello");
		fileChooser.setMultiSelectionEnabled(true);

		int response = fileChooser.showSaveDialog(null);

		List<FileDTO> files = new ArrayList<>();

		if (response == JFileChooser.APPROVE_OPTION) {
			File[] filesImported = fileChooser.getSelectedFiles();
			for (File f : filesImported) {
				File file = new File(f.getAbsolutePath());
				try {
				files.add(new FileDTO(file.getName(), readFileAsString(file.getAbsolutePath())));
				} catch (Exception e) {
					logger.error(e.getMessage());
				}
			}
		}
		return files;
	}

	private static String readFileAsString(String fileName) throws Exception {
		String data = "";
		data = new String(Files.readAllBytes(Paths.get(fileName)));
		return data;
	}
}

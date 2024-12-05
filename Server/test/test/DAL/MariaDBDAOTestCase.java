// package test.DAL;

// import java.util.ArrayList;
// import java.util.List;

// import org.junit.jupiter.api.AfterEach;
// import org.junit.jupiter.api.Assertions;
// import org.junit.jupiter.api.BeforeAll;
// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.DisplayName;
// import org.junit.jupiter.api.Test;

// import Common.FileDTO;
// import DAL.MariaDBDAO;
// import test.utils.ExcelUtils;

// public class MariaDBDAOTestCase {

// 	static MariaDBDAO mariaDBDAO;
// 	ExcelUtils excelDAOSheet;
	
// 	@Test
// 	@BeforeAll
// 	@DisplayName("Initialize MariaDBDAO")
// 	static void inititalize() {
// 		mariaDBDAO = new MariaDBDAO();
// 	}
	
// 	@BeforeEach
//     void initialize() throws Exception {
// 		excelDAOSheet = new ExcelUtils("TestDAO");
//     }
	
// 	// Get Files Test Cases
// 	@Test
// 	@DisplayName("Get All Files From Empty DB")
// 	void getAllFilesFromEmptyDB () {
// 		Assertions.assertEquals(new ArrayList<FileDTO>(), mariaDBDAO.getFiles());
// 	}
	
// 	@Test
// 	@DisplayName("Get All Files From DB After Creating")
// 	void getAllFilesFromDBAfterCreating () {

// 		String fileName = excelDAOSheet.getCellDataString(1, 1);
// 		String fileContent = excelDAOSheet.getCellDataString(1,2);
// 		boolean resultSet = mariaDBDAO.createFile(fileName, fileContent);
// 		boolean resultGet = false;

// 		List<FileDTO> files = mariaDBDAO.getFiles();
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(fileName) && files.get(i).getContent().contentEquals(fileContent))
// 			{
// 				resultGet = true;
// 				break;
// 			}
// 		}
		
// 		Assertions.assertTrue(resultGet && resultSet);
// 	}
	
// 	@Test
// 	@DisplayName("Get All Files From DB Before Creating")
// 	void getAllFilesFromDBBeforeCreating () {

// 		String fileName = excelDAOSheet.getCellDataString(1, 1);
// 		String fileContent = excelDAOSheet.getCellDataString(1,2);
// 		boolean resultGet = false;

// 		List<FileDTO> files = mariaDBDAO.getFiles();
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(fileName) && files.get(i).getContent().contentEquals(fileContent))
// 			{
// 				resultGet = true;
// 				break;
// 			}
// 		}

// 		boolean resultSet = mariaDBDAO.createFile(fileName, fileContent);
// 		Assertions.assertTrue(resultGet == false && resultSet);
// 	}
	
// 	// Get File Test Cases
// 	@Test
// 	@DisplayName("Get File From Empty DB")
// 	void getFileFromEmptyDB () {
// 		Assertions.assertEquals(null, mariaDBDAO.getFile(0));
// 	}
	
// 	@Test
// 	@DisplayName("Get File From DB After Creating")
// 	void getFileFromDBAfterCreating () {

// 		String fileName = excelDAOSheet.getCellDataString(1, 1);
// 		String fileContent = excelDAOSheet.getCellDataString(1,2);
// 		boolean resultSet = mariaDBDAO.createFile(fileName, fileContent);
// 		boolean resultGet = false;

// 		List<FileDTO> files = mariaDBDAO.getFiles();
// 		int fileID = 0;
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(fileName) && files.get(i).getContent().contentEquals(fileContent))
// 			{
// 				fileID = files.get(i).getId();
// 				break;
// 			}
// 		}
		
// 		if (mariaDBDAO.getFile(fileID).getName().contentEquals(fileName) && mariaDBDAO.getFile(fileID).getContent().contentEquals(fileContent))
// 		{
// 			resultGet = true;
// 		}
		
// 		Assertions.assertTrue(resultGet && resultSet);
// 	}
	
// 	@Test
// 	@DisplayName("Get File From DB Before Creating")
// 	void getFileFromDBBeforeCreating() {

// 		String fileName = excelDAOSheet.getCellDataString(1, 1);
// 		String fileContent = excelDAOSheet.getCellDataString(1,2);
// 		boolean resultGet = mariaDBDAO.getFile(0) != null;

// 		boolean resultSet = mariaDBDAO.createFile(fileName, fileContent);
// 		Assertions.assertTrue(resultGet == false && resultSet);
// 	}
	
// 	// Delete File Test Cases
// 	@Test
// 	@BeforeEach
// 	@DisplayName("Delete All")
// 	void deleteAll() {
// 		List<FileDTO> files = mariaDBDAO.getFiles();
// 		for (int i = 0; i < files.size(); i++) {
// 			mariaDBDAO.deleteFile(files.get(i).getId());
// 		}
		
// 		Assertions.assertEquals(new ArrayList<FileDTO>(), mariaDBDAO.getFiles());
// 	}
	
// 	@Test
// 	@DisplayName("Delete All From Empty DB")
// 	void deleteAllFromEmptyDB() {
// 		List<FileDTO> files = mariaDBDAO.getFiles();
// 		for (int i = 0; i < files.size(); i++) {
// 			mariaDBDAO.deleteFile(files.get(i).getId());
// 		}
		
// 		Assertions.assertEquals(new ArrayList<FileDTO>(), mariaDBDAO.getFiles());
// 	}
	
// 	@Test
// 	@DisplayName("Delete File After Creating")
// 	void deleteFileAfterCreating() {
		
// 		String fileName = excelDAOSheet.getCellDataString(1, 1);
// 		String fileContent = excelDAOSheet.getCellDataString(1,2);
// 		boolean resultSet = mariaDBDAO.createFile(fileName, fileContent);
// 		boolean resultGet = false;

// 		List<FileDTO> files = mariaDBDAO.getFiles();
		
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(fileName) && files.get(i).getContent().contentEquals(fileContent))
// 			{
// 				mariaDBDAO.deleteFile(files.get(i).getId());
// 			}
// 		}
		
// 		files = mariaDBDAO.getFiles();
		
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(fileName) && files.get(i).getContent().contentEquals(fileContent))
// 			{
// 				resultGet = true;
// 				break;
// 			}
// 		}

// 		Assertions.assertTrue(resultGet == false && resultSet);
// 	}
	
// 	@Test
// 	@DisplayName("Delete File Before Creating")
// 	void deleteFileBeforeCreating() {

// 		String fileName = excelDAOSheet.getCellDataString(1, 1);
// 		String fileContent = excelDAOSheet.getCellDataString(1,2);
// 		List<FileDTO> files = mariaDBDAO.getFiles();
		
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(fileName) && files.get(i).getContent().contentEquals(fileContent))
// 			{
// 				mariaDBDAO.deleteFile(files.get(i).getId());
// 			}
// 		}
		
// 		boolean resultSet = mariaDBDAO.createFile(fileName, fileContent);
// 		boolean resultGet = false;
		
// 		files = mariaDBDAO.getFiles();
		
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(fileName) && files.get(i).getContent().contentEquals(fileContent))
// 			{
// 				resultGet = true;
// 				break;
// 			}
// 		}

// 		Assertions.assertTrue(resultGet && resultSet);
// 	}
	
// 	// Create File Test Cases
// 	@Test
// 	@DisplayName("Create File")
// 	void createFile() {
// 		String fileName = excelDAOSheet.getCellDataString(1, 1);
// 		String fileContent = excelDAOSheet.getCellDataString(1,2);
// 		boolean resultSet = mariaDBDAO.createFile(fileName, fileContent);
// 		List<FileDTO> files = mariaDBDAO.getFiles();
// 		boolean resultGet = false;
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(fileName) && files.get(i).getContent().contentEquals(fileContent))
// 			{
// 				resultGet = true;
// 				break;
// 			}
// 		}
		
// 		Assertions.assertTrue(resultGet && resultSet);
// 	}
	
// 	@Test
// 	@DisplayName("Create Duplicate File")
// 	void createDuplicateFile() {
// 		String fileName = excelDAOSheet.getCellDataString(1, 1);
// 		String fileContent = excelDAOSheet.getCellDataString(1,2);
// 		boolean resultSet = mariaDBDAO.createFile(fileName, fileContent);
// 		boolean resultSetDuplicate = mariaDBDAO.createFile(fileName, fileContent);

// 		Assertions.assertTrue(resultSetDuplicate == false && resultSet);
// 	}
	
// 	@Test
// 	@DisplayName("Create Empty File Name")
// 	void createEmptyFileName() {
// 		String fileName = excelDAOSheet.getCellDataString(2, 1);
// 		String fileContent = excelDAOSheet.getCellDataString(2,2);
// 		boolean resultSet = mariaDBDAO.createFile(fileName, fileContent);
// 		List<FileDTO> files = mariaDBDAO.getFiles();
// 		boolean resultGet = false;
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(fileName))
// 			{
// 				String content = "";
// 				for (int j = 0; j < files.get(i).getPages().size(); j++)
// 				{
// 					content += files.get(i).getPages().get(j).getContent();
// 				}

// 				resultGet = fileContent.contentEquals(content);
// 				break;
// 			}
// 		}
		
// 		Assertions.assertTrue(resultGet && resultSet);
// 	}

// 	@Test
// 	@DisplayName("Create Empty File Content")
// 	void createEmptyFileContent() {
// 		String fileName = excelDAOSheet.getCellDataString(3, 1);
// 		String fileContent = excelDAOSheet.getCellDataString(3,2);
// 		boolean resultSet = mariaDBDAO.createFile(fileName, fileContent);
// 		List<FileDTO> files = mariaDBDAO.getFiles();
// 		boolean resultGet = false;
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(fileName))
// 			{
// 				String content = "";
// 				for (int j = 0; j < files.get(i).getPages().size(); j++)
// 				{
// 					content += files.get(i).getPages().get(j).getContent();
// 				}

// 				resultGet = fileContent.contentEquals(content);
// 				break;
// 			}
// 		}
		
// 		Assertions.assertTrue(resultGet && resultSet);
// 	}
	
// 	@Test
// 	@DisplayName("Create Empty File Name And Empty File Content")
// 	void createEmptyFileNameAndEmptyFileContent() {
// 		String fileName = excelDAOSheet.getCellDataString(4, 1);
// 		String fileContent = excelDAOSheet.getCellDataString(4,2);
// 		boolean resultSet = mariaDBDAO.createFile(fileName, fileContent);
// 		List<FileDTO> files = mariaDBDAO.getFiles();
// 		boolean resultGet = false;
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(fileName))
// 			{
// 				String content = "";
// 				for (int j = 0; j < files.get(i).getPages().size(); j++)
// 				{
// 					content += files.get(i).getPages().get(j).getContent();
// 				}

// 				resultGet = fileContent.contentEquals(content);
// 				break;
// 			}
// 		}
		
// 		Assertions.assertTrue(resultGet && resultSet);
// 	}
	
// 	@Test
// 	@DisplayName("Create File Name To Max Limit 255")
// 	void createFileNameToMaxLimitn255() {
// 		String fileName = excelDAOSheet.getCellDataString(5, 1);
// 		String fileContent = excelDAOSheet.getCellDataString(5,2);
// 		boolean resultSet = mariaDBDAO.createFile(fileName, fileContent);
// 		List<FileDTO> files = mariaDBDAO.getFiles();
// 		boolean resultGet = false;
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(fileName))
// 			{
// 				resultGet = true;
// 				break;
// 			}
// 		}
		
// 		Assertions.assertTrue(resultGet && resultSet);
// 	}
	
// 	@Test
// 	@DisplayName("Create File Name Greater than 255")
// 	void createFileNameGreaterThan255() {
// 		String fileName = excelDAOSheet.getCellDataString(6, 1);
// 		String fileContent = excelDAOSheet.getCellDataString(6,2);
// 		boolean resultSet = mariaDBDAO.createFile(fileName, fileContent);
// 		List<FileDTO> files = mariaDBDAO.getFiles();
// 		boolean resultGet = false;
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(fileName))
// 			{
// 				resultGet = true;
// 				break;
// 			}
// 		}
		
// 		Assertions.assertFalse(resultGet && resultSet);
// 	}
	
// 	// Update File Test Cases
// 	@Test
// 	@DisplayName("Update File Name After Creating")
// 	void updateFileNameAfterCreating() {
// 		String fileName = excelDAOSheet.getCellDataString(7, 1);
// 		String fileContent = excelDAOSheet.getCellDataString(7,2);
// 		boolean resultSet = mariaDBDAO.createFile(fileName, fileContent);
// 		List<FileDTO> files = mariaDBDAO.getFiles();
// 		FileDTO file = null;
// 		boolean resultGet = false;
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(fileName) && files.get(i).getContent().contentEquals(fileContent))
// 			{
// 				file = files.get(i);
// 				break;
// 			}
// 		}
		
// 		String newFileName = excelDAOSheet.getCellDataString(7, 3);
// 		boolean resultUpdate = mariaDBDAO.updateFilePage(file.getId(), file.getPages().get(0).getPage_number(), newFileName, file.getPages().get(0).getContent());
		
// 		files = mariaDBDAO.getFiles();
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(newFileName) && files.get(i).getId() == file.getId())
// 			{
// 				resultGet = true;
// 				break;
// 			}
// 		}
		
// 		Assertions.assertTrue(resultGet && resultSet && resultUpdate);
// 	}
	
// 	@Test
// 	@DisplayName("Update File Page Content After Creating")
// 	void updateFilePageContentAfterCreating() {
// 		String fileName = excelDAOSheet.getCellDataString(8, 1);
// 		String fileContent = excelDAOSheet.getCellDataString(8,2);
// 		boolean resultSet = mariaDBDAO.createFile(fileName, fileContent);
// 		List<FileDTO> files = mariaDBDAO.getFiles();
// 		FileDTO file = null;
// 		boolean resultGet = false;
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(fileName) && files.get(i).getContent().contentEquals(fileContent))
// 			{
// 				file = files.get(i);
// 				break;
// 			}
// 		}
		
// 		String newFileContent = excelDAOSheet.getCellDataString(8, 4);
// 		boolean resultUpdate = mariaDBDAO.updateFilePage(file.getId(), file.getPages().get(0).getPage_number(), file.getName(), newFileContent);
		
// 		files = mariaDBDAO.getFiles();
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getContent().contentEquals(newFileContent) && files.get(i).getId() == file.getId())
// 			{
// 				resultGet = true;
// 				break;
// 			}
// 		}
		
// 		Assertions.assertTrue(resultGet && resultSet && resultUpdate);
// 	}
	
// 	@Test
// 	@DisplayName("Update File Name to Max Limit 255")
// 	void updateFileNameToMaxLimit255() {
// 		String fileName = excelDAOSheet.getCellDataString(9, 1);
// 		String fileContent = excelDAOSheet.getCellDataString(9,2);
// 		boolean resultSet = mariaDBDAO.createFile(fileName, fileContent);
// 		List<FileDTO> files = mariaDBDAO.getFiles();
// 		FileDTO file = null;
// 		boolean resultGet = false;
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(fileName) && files.get(i).getContent().contentEquals(fileContent))
// 			{
// 				file = files.get(i);
// 				break;
// 			}
// 		}
		
// 		String newFileName = excelDAOSheet.getCellDataString(9, 3);
// 		boolean resultUpdate = mariaDBDAO.updateFilePage(file.getId(), file.getPages().get(0).getPage_number(), newFileName, file.getPages().get(0).getContent());
		
// 		files = mariaDBDAO.getFiles();
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(newFileName) && files.get(i).getId() == file.getId())
// 			{
// 				resultGet = true;
// 				break;
// 			}
// 		}
		
// 		Assertions.assertTrue(resultGet && resultSet && resultUpdate);
// 	}
	
// 	@Test
// 	@DisplayName("Update File Name to Greater than 255")
// 	void updateFileNameToGreaterThan255() {
// 		String fileName = excelDAOSheet.getCellDataString(10, 1);
// 		String fileContent = excelDAOSheet.getCellDataString(10,2);
// 		boolean resultSet = mariaDBDAO.createFile(fileName, fileContent);
// 		List<FileDTO> files = mariaDBDAO.getFiles();
// 		FileDTO file = null;
// 		boolean resultGet = false;
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(fileName) && files.get(i).getContent().contentEquals(fileContent))
// 			{
// 				file = files.get(i);
// 				break;
// 			}
// 		}
		
// 		String newFileName = excelDAOSheet.getCellDataString(10, 3);
// 		boolean resultUpdate = mariaDBDAO.updateFilePage(file.getId(), file.getPages().get(0).getPage_number(), newFileName, file.getPages().get(0).getContent());
		
// 		files = mariaDBDAO.getFiles();
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(newFileName) && files.get(i).getId() == file.getId())
// 			{
// 				resultGet = true;
// 				break;
// 			}
// 		}
		
// 		Assertions.assertTrue(resultGet == false && resultSet && resultUpdate == false);
// 	}
	
// 	@Test
// 	@DisplayName("Update File Name To Empty")
// 	void updateFileNameToEmpty() {
// 		String fileName = excelDAOSheet.getCellDataString(1, 1);
// 		String fileContent = excelDAOSheet.getCellDataString(1,2);
// 		boolean resultSet = mariaDBDAO.createFile(fileName, fileContent);
// 		List<FileDTO> files = mariaDBDAO.getFiles();
// 		FileDTO file = null;
// 		boolean resultGet = false;
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(fileName) && files.get(i).getContent().contentEquals(fileContent))
// 			{
// 				file = files.get(i);
// 				break;
// 			}
// 		}
		
// 		String newFileName = excelDAOSheet.getCellDataString(1,3);
// 		boolean resultUpdate = mariaDBDAO.updateFilePage(file.getId(), file.getPages().get(0).getPage_number(), newFileName, file.getPages().get(0).getContent());
		
// 		files = mariaDBDAO.getFiles();
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(newFileName) && files.get(i).getId() == file.getId())
// 			{
// 				resultGet = true;
// 				break;
// 			}
// 		}
		
// 		Assertions.assertTrue(resultGet && resultSet && resultUpdate);
// 	}
	
// 	@Test
// 	@DisplayName("Update File Content To Empty")
// 	void updateFileContentToEmpty() {
// 		String fileName = excelDAOSheet.getCellDataString(1, 1);
// 		String fileContent = excelDAOSheet.getCellDataString(1,2);
// 		boolean resultSet = mariaDBDAO.createFile(fileName, fileContent);
// 		List<FileDTO> files = mariaDBDAO.getFiles();
// 		FileDTO file = null;
// 		boolean resultGet = false;
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getName().contentEquals(fileName) && files.get(i).getContent().contentEquals(fileContent))
// 			{
// 				file = files.get(i);
// 				break;
// 			}
// 		}
		
// 		String newFileContent = excelDAOSheet.getCellDataString(1,4);
// 		boolean resultUpdate = mariaDBDAO.updateFilePage(file.getId(), file.getPages().get(0).getPage_number(), file.getName(), newFileContent);
		
// 		files = mariaDBDAO.getFiles();
// 		for (int i = 0; i < files.size(); i++) {
// 			if (files.get(i).getContent().contentEquals(newFileContent) && files.get(i).getId() == file.getId())
// 			{
// 				resultGet = true;
// 				break;
// 			}
// 		}
		
// 		Assertions.assertTrue(resultGet && resultSet && resultUpdate);
// 	}
	
// 	@AfterEach
//     public void endTests()
//     {
// 		excelDAOSheet.closeExcel();;
//     }
// }
package test.utils;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	
	static XSSFWorkbook workbook;
	static XSSFSheet sheet;

	public ExcelUtils(String sheetName) {
		
		try {
			String projectPath = System.getProperty("user.dir");
			workbook = new XSSFWorkbook(projectPath + "/resources/testcase_data.xlsx");
			sheet = workbook.getSheet(sheetName);
	        if (sheet == null) {
	            System.out.println("Sheet not found: " + sheetName);
	        }
			
		} catch (IOException e) {
	        e.printStackTrace();
		}
	}
	
	public void getRowCount() {
			int rowCount = sheet.getPhysicalNumberOfRows();
			System.out.println("No of rows: " + rowCount);
	}
	
	public String getCellDataString(int rowNum, int colNum) {
	    if (sheet.getRow(rowNum) == null) {
	        return ""; 
	    }
	    
	    if (sheet.getRow(rowNum).getCell(colNum) == null) {
	    	return ""; 
	    }
	    
	    String cellStringData = sheet.getRow(rowNum).getCell(colNum).getStringCellValue();
	    return cellStringData;
	}
//	
//	public void getCellDataString1() {
//		String cellStringData = sheet.getRow(0).getCell(0).getStringCellValue();
//		System.out.println(cellStringData);
//	}
	
	public int getCellDataNumber(int rowNum, int colNum) {
		int cellNumData = (int)sheet.getRow(rowNum).getCell(colNum).getNumericCellValue();
		return cellNumData;
	}
	
	public void closeExcel() {
		try {
			workbook.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		ExcelUtils excelUtils = new ExcelUtils("TestCRUD");
//		System.out.println(excelUtils.getCellDataString(1,1));
//		System.out.println(excelUtils.getCellDataString(1,2));
//	}

}

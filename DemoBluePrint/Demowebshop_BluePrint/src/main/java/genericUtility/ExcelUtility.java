package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDateTime;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
public String getStringDataFromExcel(String path,String sheetName,int rowIndex,int cellIndex) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new  FileInputStream(path);
	Workbook wb=WorkbookFactory.create(fis);
	return wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex).getStringCellValue();
}

public double getNumberDataFromExcel(String path,String sheetName,int rowIndex,int cellIndex) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new  FileInputStream(path);
	Workbook wb=WorkbookFactory.create(fis);
	return wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex).getNumericCellValue();
}

public boolean getBooleanDataFromExcel(String path,String sheetName,int rowIndex,int cellIndex) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new  FileInputStream(path);
	Workbook wb=WorkbookFactory.create(fis);
	return wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex).getBooleanCellValue();
}

public LocalDateTime getDateAndTimeDataFromExcel(String path,String sheetName,int rowIndex,int cellIndex) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new  FileInputStream(path);
	Workbook wb=WorkbookFactory.create(fis);
	return wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex).getLocalDateTimeCellValue();
}
}

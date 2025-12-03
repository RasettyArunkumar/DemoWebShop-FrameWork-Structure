package file_Library;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class File_Lib {
	public static FileInputStream fis;
	public static FileOutputStream fos;
	public static Workbook wb;

	public String readDataProperty(String path, String key) throws IOException {
		fis = new FileInputStream(path);
		Properties prop = new Properties();
		prop.load(fis);
		String res = prop.getProperty(key);
		return res;
	}

	public String readDataExcel(String path, String sheetName, int rowIndex, int cellIndex) throws IOException {
		fis = new FileInputStream(path);
		wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex).getStringCellValue();
		return data;
	}

	public void setCellData(String path,String sheetName,int rowIndex,int cellIndex,String value) throws EncryptedDocumentException, IOException {
		fis=new FileInputStream(path);
		wb=WorkbookFactory.create(fis);
		wb.getSheet(sheetName).createRow(rowIndex).createCell(cellIndex).setCellValue(value);
		fos=new FileOutputStream(path);
		wb.write(fos);
	}
}

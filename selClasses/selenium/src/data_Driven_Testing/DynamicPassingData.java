package data_Driven_Testing;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class DynamicPassingData {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		FileInputStream file1=new FileInputStream("./TestData_Assignments/DemoRegister.xlsx");
		
		Workbook wb = WorkbookFactory.create(file1);
		
		Sheet sheet = wb.getSheet("Register");
		Row row = sheet.getRow(1);
		Cell cell = row.createCell(5);
		
		cell.setCellType(CellType.STRING);
		cell.setCellValue("pass");
		
		FileOutputStream file2=new FileOutputStream("./TestData_Assignments/DemoRegister.xlsx");
		
		wb.write(file2);
		
		wb.close();
	}
}

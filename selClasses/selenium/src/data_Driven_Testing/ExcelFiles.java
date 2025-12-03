package data_Driven_Testing;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExcelFiles {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream file = new FileInputStream(System.getProperty("user.dir") + "/TestData/TestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(file);
		org.apache.poi.ss.usermodel.Sheet sheet = wb.getSheetAt(0);

		Row row = sheet.getRow(0);
		int lastRow = sheet.getLastRowNum();
		int lastNum = row.getLastCellNum();
		
 List<String> myList=new ArrayList<String>();
		for (int i = 0; i <=lastRow; i++) {

			for (int j = 0; j <lastNum; j++) {

				String value = wb.getSheet("sheet1").getRow(i).getCell(j).getStringCellValue();
				System.out.print(value+" "+"\t");
				
			}
			System.out.println();
		}
		
			}

}

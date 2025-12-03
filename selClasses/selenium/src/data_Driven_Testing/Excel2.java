package data_Driven_Testing;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDateTime;


import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Excel2 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream file = new FileInputStream("./TestData/TestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(file);
		String url = wb.getSheet("Sheet1").getRow(1).getCell(0).getStringCellValue();
		System.out.println("Url: " + url);
		String email = wb.getSheet("Sheet1").getRow(1).getCell(1).getStringCellValue();
		System.out.println("Email: " + email);
		String pwd = wb.getSheet("Sheet1").getRow(1).getCell(2).getStringCellValue();
		System.out.println("password: " + pwd);
		int price = (int) wb.getSheet("Sheet1").getRow(1).getCell(3).getNumericCellValue();
		boolean status = wb.getSheet("Sheet1").getRow(1).getCell(4).getBooleanCellValue();
		LocalDateTime date = wb.getSheet("Sheet1").getRow(1).getCell(5).getLocalDateTimeCellValue();
		System.out.println("Price: "+price);
		System.out.println("Status: "+status);
		System.out.println("Date: "+date);
		
		WebDriver driver=new ChromeDriver();
		driver.get(url);

	}

}

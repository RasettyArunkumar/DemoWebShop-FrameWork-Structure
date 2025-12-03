package sauceDemo;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo3 {
	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");

		FileInputStream file1 = new FileInputStream("./TestData_Assignments/sauceloginData.xlsx");
		Workbook wb = WorkbookFactory.create(file1);
		org.apache.poi.ss.usermodel.Sheet sheet = wb.getSheet("loginData");

		int lastRow = sheet.getLastRowNum();
		int lastCell = sheet.getRow(0).getLastCellNum();

		List<String> myList = new ArrayList<String>();

		for (int i = 1; i < lastRow; i++) {
			for (int c = 0; c < lastCell; c++) {
				String data;
				try {
					data = wb.getSheet("loginData").getRow(i).getCell(c).getStringCellValue();
				} catch (Exception e) {
					data = "";
				}
				System.out.println(data);
				myList.add(data);
			}
		}

		Sauce_Pom sp = new Sauce_Pom(driver);

		FileOutputStream file2 = new FileOutputStream("./TestData/sauceloginData.xlsx");

		String exp_url = "https://www.saucedemo.com/inventory.html";

		for (int r = 0; r < myList.size(); r++) {
			if (myList.get(r) != " ") {
				sp.getUserName().sendKeys(myList.get(r));
				Thread.sleep(2000);

				String pass = myList.get(r + 1);
				sp.getPwd().sendKeys(pass);
				Thread.sleep(2000);
			}
			sp.getLoginBtn().click();

			if (driver.getCurrentUrl().equals(exp_url)) {

				sp.getMenu().click();
				sp.getLogout().click();
				Thread.sleep(2000);

				sheet.getRow(r).getCell(2).setCellValue("pass");
				System.out.println("passed");

			}

			else {

				sp.getUserName().clear();
				Thread.sleep(2000);
				sp.getPwd().clear();
				Thread.sleep(1000);

				sheet.getRow(r).createCell(2).setCellValue("fail");
				System.out.println("failed");

			}
		}
		wb.write(file2);
		wb.close();
		file2.close();

		driver.close();
	}
}

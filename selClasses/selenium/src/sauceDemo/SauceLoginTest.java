package sauceDemo;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SauceLoginTest {
	static WebDriver driver;

	@BeforeClass
	void launch() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");
	}

	/*
	 * @AfterClass void shutDown() { driver.quit(); }
	 */

	@Test
	void loginTest() throws IOException, InterruptedException {

		List<WebElement> allUserNames = driver.findElements(By.xpath("//div[@id='login_credentials']"));

		FileInputStream file1 = new FileInputStream("./TestData_Assignments/sauceloginData.xlsx");
		Workbook wb = WorkbookFactory.create(file1);
		org.apache.poi.ss.usermodel.Sheet sheet = wb.getSheet("loginData");

		int lastRow = sheet.getLastRowNum();
		int lastCell = sheet.getRow(0).getLastCellNum();

		WebElement userName = driver.findElement(By.id("user-name"));
		WebElement password = driver.findElement(By.id("password"));
		WebElement loginbtn = driver.findElement(By.id("login-button"));
		
		FileOutputStream file2=new FileOutputStream("./TestData_Assignments/sauceloginData.xlsx");
		XSSFWorkbook owb=new XSSFWorkbook();

		for (int r = 1; r < lastRow; r++) {
			Row row = sheet.getRow(r);
			for (int c = 0; c < lastCell; c++) {
				Cell cell = row.getCell(c);
				Thread.sleep(1000);
				userName.sendKeys(cell.toString());
				Thread.sleep(1000);
				password.sendKeys(cell.toString());
				Thread.sleep(1000);
				loginbtn.click();
				Thread.sleep(1000);
				if(driver.findElement(By.id("contents_wrapper")).isDisplayed()) {
					
					owb.getSheet("loginData").getRow(r).getCell(2).setCellValue("pass");
				}else {
					owb.getSheet("loginData").getRow(r).getCell(2).setCellValue("fail");
				}
			}
		}
		owb.write(file2);
		owb.close();
		file2.close();

	}
}

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo2 {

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

		WebElement userName = driver.findElement(By.id("user-name"));
		WebElement password = driver.findElement(By.id("password"));
		WebElement loginbtn = driver.findElement(By.id("login-button"));

		FileOutputStream file2=new FileOutputStream("./TestData_Assignments/sauceloginData.xlsx");
		XSSFWorkbook wb2=new XSSFWorkbook();
		XSSFSheet sheet2 = wb2.createSheet("loginData");
		

		String exp_url = "https://www.saucedemo.com/inventory.html";
		for (int r = 1; r < lastRow; r++) {
			Row row = sheet.getRow(r);
		 XSSFRow row2 = sheet2.createRow(r);
			for (int c = 0; c < lastCell; c++) {
				Cell cell = row.getCell(c);
				XSSFCell cell2 = row2.createCell(3);
				Thread.sleep(2000);
				userName.sendKeys(cell.toString());

				Thread.sleep(1000);
				password.sendKeys(cell.toString());
				Thread.sleep(1000);
				loginbtn.click();
				Thread.sleep(1000);

				if (driver.getCurrentUrl().equals(exp_url)) {

					cell2.setCellValue("pass");

				}

				else {
					cell2.setCellValue("fail");
				}
			}
		}

	}

}

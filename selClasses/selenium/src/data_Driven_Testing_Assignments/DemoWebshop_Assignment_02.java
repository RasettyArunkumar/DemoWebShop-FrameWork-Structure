package data_Driven_Testing_Assignments;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebshop_Assignment_02 {
	public static void main(String[] args) throws IOException {
		FileInputStream file1 = new FileInputStream(
					System.getProperty("user.dir") + "/TestData_Assignments/demoWebShop.properties");
		Properties prop = new Properties();
		prop.load(file1);
		String url = prop.getProperty("url");
		String registerLink = prop.getProperty("register");
		String registerBtn = prop.getProperty("registerId");

		FileInputStream file2 = new FileInputStream(
					System.getProperty("user.dir") + "/TestData_Assignments/DemoRegister.xlsx");
		Workbook wb = WorkbookFactory.create(file2);
		Sheet sheet = wb.getSheet("Register");
		Row row = sheet.getRow(0);
		int lastCell = row.getLastCellNum();

		List<String> list = new ArrayList<String>();

		for (int i = 0; i < lastCell; i++) {
			String data = sheet.getRow(1).getCell(i).getStringCellValue();
			list.add(data);

		}

		System.out.println(list);
		String fName = list.get(0);
		String lName = list.get(1);
		String email = list.get(2);
		String pwd = list.get(3);
		String cPwd = list.get(4);

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get(url);

		driver.findElement(By.cssSelector(registerLink)).click();

		driver.findElement(By.id("gender-male")).click();

		driver.findElement(By.id("FirstName")).sendKeys(fName);

		driver.findElement(By.id("LastName")).sendKeys(lName);

		driver.findElement(By.id("Email")).sendKeys(email);

		driver.findElement(By.id("Password")).sendKeys(pwd);

		driver.findElement(By.id("ConfirmPassword")).sendKeys(cPwd);

		driver.findElement(By.id(registerBtn)).click();

		String errorMsg = driver.findElement(By.cssSelector(".validation-summary-errors")).getText();
		System.out.println("Message: " + errorMsg);

		driver.quit();

	}
}

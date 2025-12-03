package pom_Assignments;

import java.io.File;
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
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;


public class ShopifyDriver {

	public static void main(String[] args) throws IOException, InterruptedException {
		FileInputStream file1 = new FileInputStream("./TestData/shopify.properties");
		Properties prop = new Properties();
		prop.load(file1);
		String url = prop.getProperty("url");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get(url);

		FileInputStream file2 = new FileInputStream("./TestData/shopify.xlsx");
		Workbook wb = WorkbookFactory.create(file2);
		Sheet sheet = wb.getSheet("signup");

		Row row = sheet.getRow(0);
		int lastCell = row.getLastCellNum();
		List<String> list = new ArrayList<String>();
		for (int i = 0; i < lastCell; i++) {
			String data = sheet.getRow(1).getCell(i).getStringCellValue();
			list.add(data);
		}

		String fname = list.get(0);
		String lname = list.get(1);
		String email = list.get(2);
		String pwd = list.get(3);

		ShopifyPom sp = new ShopifyPom(driver);
		
		sp.getSignUp().click();
		
		sp.getPfname().sendKeys(fname);
		sp.getPlname().sendKeys(lname);
		sp.getPemail().sendKeys(email);
		sp.getPpwd().sendKeys(pwd);

		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/shopify.png");
		FileHandler.copy(temp, dest);

	}

}

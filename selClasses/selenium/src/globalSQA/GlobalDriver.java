package globalSQA;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class GlobalDriver {
	WebDriver driver;

	@BeforeClass
	public void launch() throws IOException {
		FileInputStream file1 = new FileInputStream(
				System.getProperty("user.dir") + "/TestData_Assignments/globalsqa.properties");
		Properties prop = new Properties();
		prop.load(file1);
		String url = prop.getProperty("url");

		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	@AfterClass
	public void shutDown() {
		driver.quit();
	}

	@Test
	public void operations() throws IOException {

		Global_Pom gp = new Global_Pom(driver);
		driver.switchTo().frame(gp.getFrame1());

		Actions act = new Actions(driver);
		act.dragAndDrop(gp.getImg1(), gp.getTrash()).perform();
		act.moveToElement(gp.getImg2()).clickAndHold().moveToElement(gp.getTrash()).release().perform();

		driver.switchTo().defaultContent();

		gp.getCheetSheet().click();

		driver.navigate().back();
		driver.navigate().forward();

		gp.getSqlCheatSheet().click();

		String parentId = driver.getWindowHandle();
		Set<String> allIds = driver.getWindowHandles();

		for (String id : allIds) {
			driver.switchTo().window(id);
			if (!id.equals(parentId)) {
				break;
			}
		}

		// act.scrollToElement(gp.getSqlJoins()).perform();

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", gp.getSqlJoins());
		
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(gp.getSqlJoins()));
		
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./ScreenShots/globalSQA.png");
		FileHandler.copy(temp, dest);

	}
}

package takesScreenShot_Assignments;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_02 {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		Thread.sleep(2000);

		driver.get("https://demowebshop.tricentis.com/");
		WebElement homePage = driver.findElement(By.xpath("//div[@class='master-wrapper-page']"));
		System.out.println("Welcome page is displayed: " + homePage.isDisplayed());

		Thread.sleep(2000);

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("history.go()", "");

		Thread.sleep(2000);

		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		
		Thread.sleep(2000);
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./ScreenShots/demoWebBottom.png");
		org.openqa.selenium.io.FileHandler.copy(temp, dest);

		WebElement fb = driver.findElement(By.xpath("//a[text()='Facebook']"));
		js.executeScript("arguments[0].click()", fb);
 
		Thread.sleep(2000);
		
		List<String> listIds = new ArrayList(driver.getWindowHandles());
		String fbTab = listIds.get(1);
		driver.switchTo().window(fbTab);
		driver.findElement(By.xpath("//span[contains(text(),'Create ')]")).click();

		Thread.sleep(2000);
		
		List<String> listIds2 = new ArrayList(driver.getWindowHandles());
		String createAccTab = listIds2.get(2);
		driver.switchTo().window(createAccTab);
		
		Thread.sleep(2000);
		
		WebElement fname = driver.findElement(By.xpath("//input[@name='firstname']"));
		js.executeScript("arguments[0].value='selenium'", fname);

		Thread.sleep(3000);
		
		String sgnColor = driver.findElement(By.xpath("//button[text()='Sign Up']")).getCssValue("background-color");
		System.out.println("Background color of sign btn: " + sgnColor);

		Thread.sleep(3000);
		
		driver.quit();
	}

}

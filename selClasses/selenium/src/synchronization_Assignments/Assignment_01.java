package synchronization_Assignments;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment_01 {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://shoppersstack.com/");
		WebElement mobile = driver.findElement(By.xpath("//span[contains(text(),' iPhone 13 Pro max' )]"));
		JavascriptExecutor js=(JavascriptExecutor) driver;
		Thread.sleep(2000);
		js.executeScript("arguments[0].scrollIntoView(false)", mobile);
		WebDriverWait myWait=new WebDriverWait(driver, Duration.ofSeconds(5));
		myWait.until(ExpectedConditions.elementToBeClickable(mobile));
		mobile.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[contains(@id,'Check' )]")).sendKeys("560010");
		WebElement checkBtn = driver.findElement(By.xpath("//button[contains(@id,'Check' )]"));
		System.out.println("check button is enabled: "+checkBtn.isEnabled());
		myWait.until(ExpectedConditions.elementToBeClickable(checkBtn));
		checkBtn.click();
		System.out.println("check button is enabled: "+checkBtn.isEnabled());
		WebElement text = driver.findElement(By.xpath("//p[contains(text(),'Not Deliveriable' )]"));
		myWait.until(ExpectedConditions.visibilityOf(text));
		System.out.println("Message: "+text.getText());
	    TakesScreenshot ts=(TakesScreenshot) driver;
	    File temp = ts.getScreenshotAs(OutputType.FILE);
	    File dest=new File("./ScreenShots/ShoppersMobile.png");
	    FileHandler.copy(temp, dest);
	   // temp.renameTo(dest);
	    driver.close();
	}
}

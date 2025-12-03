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

public class Assignment_02 {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://demowebshop.tricentis.com/");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement visible = driver.findElement(By.xpath("//strong[contains(text(),'Featured products')]"));
		js.executeScript("arguments[0].scrollIntoView(true)", visible);
		
		driver.findElement(By.xpath("//a[contains(text(),'14.1-inch')]/../..//input")).click();
		
		WebElement msg = driver.findElement(By.xpath("//p[contains(text(),'The product has')]"));
		System.out.println("message: "+msg.getText());
		
		WebDriverWait mywait=new WebDriverWait(driver, Duration.ofSeconds(10));
		mywait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//p[@class='content']/..")));
		
		//mywait.until(ExpectedConditions.invisibilityOf(msg));
		
		driver.findElement(By.cssSelector(".ico-login")).click();
		
		driver.findElement(By.cssSelector("#Email")).sendKeys("abc123@gmail.com");
		driver.findElement(By.cssSelector("#Password")).sendKeys("@#$123");
		
		driver.findElement(By.xpath("//input[@value='Log in']")).submit();
		
		TakesScreenshot ts=(TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("./ScreenShots/demoWebShop.png");
		//FileHandler.copy(temp, dest);
		temp.renameTo(dest);
		
		driver.close();
		

	}

}

package synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FluentWait_Method {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://shoppersstack.com/products_page/113");
		driver.findElement(By.id("Check Delivery")).sendKeys("560010");
		WebElement check=driver.findElement(By.id("Check Delivery"));
	FluentWait<WebDriver> fWait=new FluentWait<WebDriver>(driver);
	   fWait.withTimeout(Duration.ofSeconds(10));
	   fWait.pollingEvery(Duration.ofSeconds(20));
	   fWait.until(ExpectedConditions.elementToBeClickable(check)).click();
	   fWait.ignoring(Exception.class);
	   

	}

}

package synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplictWait {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://shoppersstack.com/products_page/113");
		WebDriverWait myWait=new WebDriverWait( driver, Duration.ofSeconds(10));
	//	driver.findElement(By.id("Check Delivery")).sendKeys("560010");
	    myWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Check Delivery"))).sendKeys("560010");
		
	    myWait.until(ExpectedConditions.elementToBeClickable(By.id("Check"))).click();

	}

}

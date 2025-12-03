package synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Demo1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://shoppersstack.com/");

		WebDriverWait myWait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement btn = driver.findElement(By.cssSelector("#loginBtn"));
		myWait.until(ExpectedConditions.elementToBeClickable(btn));

	}

}

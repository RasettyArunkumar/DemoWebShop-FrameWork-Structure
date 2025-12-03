package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BottomOfThePage {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().deleteAllCookies();
		driver.get("https://demowebshop.tricentis.com/");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1000)", "");
		Thread.sleep(2000);

		// to go top position
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");

		Thread.sleep(2000);

		// to refresh
		js.executeScript("history.go()", "");

		Thread.sleep(2000);

		// without sendKeys()
		WebElement search = driver.findElement(By.xpath("//input[@value='Search store']"));
		js.executeScript("arguments[0].setAttribute('value','moblile')", search);

		Thread.sleep(2000);

		// without click()
		WebElement srBtn = driver.findElement(By.xpath("//input[@value='Search']"));
		js.executeScript("arguments[0].click()", srBtn);

		Thread.sleep(2000);
		
		//open the webpage in new tab
		Actions act = new Actions(driver);
		WebElement reg = driver.findElement(By.xpath("//a[text()='Register']"));
		act.keyDown(Keys.CONTROL).click(reg).keyUp(Keys.CONTROL).perform();
		
		Thread.sleep(2000);
		
		//open the webpage in new tab
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.flipkart.com/");
		
		Thread.sleep(2000);
		
		//open the webpage in new window
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.amazon.in/");

	}

}

package youTube;


import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class MouseActions {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement pointMe = driver.findElement(By.xpath("//button[text()='Point Me']"));
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)", pointMe);

		WebElement laptops = driver.findElement(By.xpath("//a[text()='Laptops']"));
		Actions act = new Actions(driver);
		Thread.sleep(2000);
		act.moveToElement(pointMe).moveToElement(laptops).click().perform();

		WebElement copyText = driver.findElement(By.xpath("//button[text()='Copy Text']"));
		act.doubleClick(copyText).perform();

		WebElement drag = driver.findElement(By.xpath("//p[contains(text(),'Drag me')]"));
		WebElement drop = driver.findElement(By.xpath("//p[contains(text(),'Drop here')]"));
		act.dragAndDrop(drag, drop).perform();

	}

}

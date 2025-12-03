package mouseActions_Assignments;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment_05 {

	public static void main(String[] args) throws InterruptedException, IOException {
		// flipkart
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://www.flipkart.com/");
		Actions a = new Actions(driver);
		WebElement fashion = driver.findElement(By.xpath("//span[text()='Fashion']"));// span[text()='Fashion']
		a.moveToElement(fashion).perform();

		WebElement watches = driver.findElement(By.xpath("//a[contains(text(),'Watches and')]"));
		a.moveToElement(watches).perform();
		WebElement watchType = driver.findElement(By.xpath("//a[text()='Men & Women Watches']"));
		a.moveToElement(watchType).click().perform();
		driver.findElement(By.partialLinkText("OMSALESS")).click();
		Set<String> id = driver.getWindowHandles();
		List<String> l = new ArrayList<String>(id);
		String childid = l.get(1);
		driver.switchTo().window(childid);
		List<WebElement> img = driver
				.findElements(By.xpath("//div[contains(@class,'DOjaWF gdgoEp col-5-12 MfqIAz')]//img"));
		System.out.println("Image count: " + img.size());
		String time = LocalDateTime.now().toString().replace(":", "-");
		Thread.sleep(3000);
		for (WebElement image : img) {
			try {
				File temp = image.getScreenshotAs(OutputType.FILE);
				File dest = new File("./ScreenShots/watch" + time + ".png");
				FileHandler.copy(temp, dest);
				Thread.sleep(1000);
				
			} 
			catch (StaleElementReferenceException e) {
				System.out.println("cannot element found");
			}
		}

	}

}

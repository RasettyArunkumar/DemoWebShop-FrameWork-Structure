package mouseActions_Assignments;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment_01 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://demoapps.qspiders.com/");

		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();

		driver.findElement(By.xpath("//section[contains(text(),'Mouse Actions')]")).click();
		driver.findElement(By.xpath("//section[text()='Drag & Drop']")).click();

		driver.findElement(By.partialLinkText("Drag Position")).click();

		Thread.sleep(2000);
		List<WebElement> details = driver.findElements(By.xpath("//div[@class='draggable']"));

		WebElement mobileDrop = driver.findElement(By.xpath("//div[contains(@class,'drop-column')][1]"));
		WebElement laptopDrop = driver.findElement(By.xpath("//div[contains(@class,'drop-column')][2]"));
		Actions a = new Actions(driver);
		System.out.println("Size: "+details.size());
		for (WebElement del : details) {
			String text = del.getText().toLowerCase();
			
			System.out.println(text);

			if (text.contains("mobile")) {
				a.dragAndDrop(del, mobileDrop).perform();

			} else if (text.contains("laptop")) {
				a.clickAndHold(del).moveToElement(laptopDrop).release().perform();

			}

			Thread.sleep(1000);
		}

		System.out.println("elements dragged succesfully....!");
		driver.quit();
	}

}

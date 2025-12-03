package popups_Assignments;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment_02 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demoapps.qspiders.com/");
		
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		
		WebElement pop = driver.findElement(By.xpath("//section[text()='Popups']"));
		Actions action=new Actions(driver);
		action.scrollToElement(pop).click(pop).perform();
	
		driver.findElement(By.xpath("//section[text()='Javascript']")).click();
		
		List<WebElement> checkBoxes = driver.findElements(By.xpath("//td[@class='px-4']"));
		for(WebElement check:checkBoxes) {
			check.click();
			Thread.sleep(1000);
		}
		
		driver.findElement(By.id("deleteButton")).click();
		
		driver.switchTo().alert().accept();
		
		driver.close();
		

	}

}

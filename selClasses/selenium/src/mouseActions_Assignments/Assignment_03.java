package mouseActions_Assignments;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment_03 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//move to aside section scroll until the others option is visible
		
		driver.get("https://demoapps.qspiders.com/");

		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		Actions a = new Actions(driver);
		 
		WebElement aside = driver.findElement(By.xpath("//aside[contains(@class,'fixed top-[11vh]')]"));
	    a.moveToElement(aside).perform();

	   WebElement others = driver.findElement(By.xpath("//section[text()='Others']"));
		a.scrollToElement(others).perform();
		
	
		
		
	  WebElement scenario = driver.findElement(By.xpath("//p[contains(text(),'Write a script')]/../.."));
		a.moveToElement(scenario).scrollByAmount(0, 100).build().perform();

	}

}

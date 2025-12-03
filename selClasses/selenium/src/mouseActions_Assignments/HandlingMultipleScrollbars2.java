package mouseActions_Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput;

public class HandlingMultipleScrollbars2 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
	WebElement left = driver.findElement(By.xpath("//section[text()='Button']"));
	Actions act=new Actions(driver);
	//act.scrollFromOrigin(WheelInput.ScrollOrigin.fromElement(left),0,200).perform();
	WebElement othersOpt = driver.findElement(By.xpath("//section[contains(text(),'Others')]"));
	act.moveToElement(left).scrollToElement(othersOpt).perform();
	WebElement bottomSect = driver.findElement(By.xpath("//p[contains(text(),'other text field')]"));
	//act.moveToElement(bottomSect).scrollToElement(bottomSect).perform();
	//To scroll for particular amount
	act.scrollFromOrigin(WheelInput.ScrollOrigin.fromElement(bottomSect), 0, 200).perform();
	}

}

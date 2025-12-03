package mouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Multiple_Scrolling {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get("https://demoapps.qspiders.com/ui?scenario=1");
	
	WebElement left = driver.findElement(By.xpath("//p[contains(text(),'show password')]"));
	Actions action=new Actions(driver);
	//scrollby is not working it working for movetoelement if you want to scroll particular amount we need to go for
	//scrollfromOrigin() method
	action.moveToElement(left).perform();
}
}

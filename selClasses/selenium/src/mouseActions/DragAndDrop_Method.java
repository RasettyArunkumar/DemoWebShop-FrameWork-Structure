package mouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop_Method {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	
	driver.get("https://www.globalsqa.com/draganddrop/#google_vignette");
	WebElement iframe = driver.findElement(By.xpath("//iframe[contains(@src,'photo-manager')]"));
	driver.switchTo().frame(iframe);
	
	WebElement img1 = driver.findElement(By.xpath("//img[contains(@alt,' High Tatras')]"));
	Actions act=new Actions(driver);
	WebElement bin = driver.findElement(By.id("trash"));
	act.dragAndDrop(img1, bin).perform();
}
}

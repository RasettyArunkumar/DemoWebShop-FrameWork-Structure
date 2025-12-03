package mouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scrolling {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://www.abhibus.com/");
		
		Actions a=new Actions(driver);
		WebElement ele = driver.findElement(By.partialLinkText("bus booking offers"));
		
		a.scrollByAmount(0, 2000).perform();
		a.scrollToElement(ele).perform();
	}

}

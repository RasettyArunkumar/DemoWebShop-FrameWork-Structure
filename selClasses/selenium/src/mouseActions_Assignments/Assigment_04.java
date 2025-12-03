package mouseActions_Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assigment_04 {

	public static void main(String[] args) {
		// myntra application handling sliders

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://www.myntra.com/");
		
		WebElement men = driver.findElement(By.xpath("//a[@data-group='men']"));
		Actions a = new Actions(driver);
		 a.moveToElement(men).perform();

		WebElement sweater = driver.findElement(By.partialLinkText("Sweaters"));
		a.moveToElement(sweater).click().perform();
		 
		WebElement rightOpt = driver.findElement(By.id("rootRailThumbRight"));

		a.clickAndHold(rightOpt).moveByOffset(-50, 0).release().perform();

		WebElement leftOpt = driver.findElement(By.id("rootRailThumbLeft"));
		a.clickAndHold(leftOpt).moveByOffset(100, 0).release().perform();
		
	}

}

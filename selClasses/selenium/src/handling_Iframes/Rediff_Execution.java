package handling_Iframes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Rediff_Execution {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.rediff.com/");
		WebElement money = driver.findElement(By.id("moneyiframe"));
		driver.switchTo().frame(money);
		driver.findElement(By.xpath("//span[text()='NSE']")).click();
		
		driver.switchTo().defaultContent();
		driver.findElement(By.partialLinkText("Sign in")).click();
	}
}

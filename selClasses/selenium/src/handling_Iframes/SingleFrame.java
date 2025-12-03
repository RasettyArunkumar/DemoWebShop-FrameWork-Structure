package handling_Iframes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SingleFrame {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	
	driver.get("https://www.rediff.com/");
	WebElement moneyFrame = driver.findElement(By.id("moneyiframe"));
	driver.switchTo().frame(moneyFrame);
	driver.findElement(By.id("//span[text()='NSE']")).click();
	driver.switchTo().parentFrame();
	driver.findElement(By.linkText("Sign in")).click();
}
}

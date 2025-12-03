package locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PartialLinkText_method {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys(";alkja");
		driver.findElement(By.id("pass")).sendKeys("12345");
		

		driver.findElement(By.partialLinkText("Forgotten")).click();
		driver.findElement(By.name("email")).sendKeys("2345677");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	

	}

}

package xpath;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByContainsText {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		//String text = driver.findElement(By.xpath("//span[contains(text(),'Instagram from')]")).getText();
		//System.out.println(text);
		Thread.sleep(10000);
		driver.findElement(By.xpath("//span[contains(text(),'Articles')]")).click();
		
		

	}

}

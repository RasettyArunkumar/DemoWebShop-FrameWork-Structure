package webDriverMethods;
import assignments.*;
import java.sql.Driver;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.TargetLocator;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchTo_Method {


	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://shoppersstack.com/products_page/27");
		Thread.sleep(10000);
		driver.findElement(By.id("compare")).click();
		Set<String> winids = driver.getWindowHandles();
		for(String id:winids) {
			driver.switchTo().window(id);
			String url = driver.getCurrentUrl();
			if(url.equals("https://www.flipkart.com/")) {
			break;
			}
			
		}
	String title=driver.getTitle();
	String url=driver.getCurrentUrl();
	System.out.println(title);
	System.out.println(url);
	driver.close();
	driver.quit();

	}

}

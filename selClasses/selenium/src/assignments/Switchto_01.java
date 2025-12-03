package assignments;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Switchto_01 {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(10000);
	driver.findElement(By.linkText("Facebook")).click();
	
	Set<String> ids = driver.getWindowHandles();
	for(String id: ids) {
		driver.switchTo().window(id);
	String url = driver.getCurrentUrl();
	if(url.contains("facebook")) {
		break;
	}
	}
	String title = driver.getTitle();
	System.out.println("Title: "+title);
	driver.quit();

	}

}

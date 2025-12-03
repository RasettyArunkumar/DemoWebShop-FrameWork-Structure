package ownMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchTo_ownMethodexp {

	public static void main(String[] args) {
		Switch1 s=new Switch1();
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://shoppersstack.com/products_page/27");
		driver.findElement(By.id("compare")).click();
		s.switchto(driver, "ebay");
	String url = driver.getCurrentUrl();
	driver.manage().window().maximize();
	System.out.println(url);
	

	}

}

package webDriverMethods;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandles_Method {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://shoppersstack.com/products_page/27");
		Thread.sleep(10000);
		driver.findElement(By.id("compare")).click();
		Thread.sleep(3000);
		Set<String> ids = driver.getWindowHandles();
		
		System.out.println(ids);
		
		for(String i:ids) {
			System.out.println(i);
		}
		
		driver.close();
		Thread.sleep(3000);
		driver.quit();

	}

}

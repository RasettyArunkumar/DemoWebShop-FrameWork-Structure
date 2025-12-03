package webDriverMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCurrentUrl {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.com/");
		String	url=driver.getCurrentUrl();
		System.out.println(url);
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("mobiles");
//		if(url.equals("https://www.myntra.com/")) {
//			System.out.println("launched");
//		}
//		else {
//			System.out.println("failed");
//		}
//		driver.close();

	}

}

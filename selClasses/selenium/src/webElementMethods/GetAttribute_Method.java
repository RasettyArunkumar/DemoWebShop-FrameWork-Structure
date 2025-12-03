package webElementMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttribute_Method {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		/*
		 * driver.get("https://www.flipkart.com/"); WebElement element =
		 * driver.findElement(By.
		 * xpath("//input[contains(@placeholder,'Search for Products,')]")); String
		 * title=element.getAttribute("title"); String placeHolder =
		 * element.getAttribute("placeholder"); System.out.println("title: "+title);
		 * System.out.println("place holder: "+placeHolder);
		 */
		driver.get("https://demowebshop.tricentis.com/");
		WebElement element = driver.findElement(By.xpath("//a[text()='Log in']"));
		String link = element.getAttribute("href");
		System.out.println("Link of Login: " + link);
		WebElement search = driver.findElement(By.xpath("//input[@id='small-searchterms']"));
		String title2 = search.getAttribute("class");
		System.out.println("Class value: " + title2);
		driver.close();
	}

}

package webElementMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTagName_Method {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		WebElement element = driver.findElement(By.xpath("//a[text()='Log in']"));
		String tagName = element.getTagName();
		System.out.println("Tag Name: " + tagName);
		Point loc = element.getLocation();
		Dimension size = element.getSize();
		Rectangle rect = element.getRect();
		System.out.println("location: "+loc);
		System.out.println("size: "+size);
		System.out.println("rect: "+rect);
		driver.close();

	}

}

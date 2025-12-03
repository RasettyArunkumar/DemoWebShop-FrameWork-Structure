package webElementMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSize_Method {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		WebElement laptop = driver.findElement(By.xpath("//img[@alt='Picture of 14.1-inch Laptop']"));
		Dimension size = laptop.getSize();
		System.out.println("Size : " + size);
		System.out.println("width : " + size.getWidth());
		System.out.println("Height : " + size.getHeight());
		driver.close();
	}

}

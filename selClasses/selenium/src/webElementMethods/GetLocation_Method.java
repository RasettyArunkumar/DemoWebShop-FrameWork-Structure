package webElementMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetLocation_Method {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		WebElement searchBox = driver.findElement(By.xpath("//input[@value='Search store']"));
		Point search=searchBox.getLocation();
		
		System.out.println("Location: "+search);
		System.out.println("Location-X: "+search.getX());
		System.out.println("Location-y: "+search.getY());
		driver.close();	
		
	}

}

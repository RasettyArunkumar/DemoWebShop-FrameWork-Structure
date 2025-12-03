package webElement_Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_02 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
		driver.get("https://www.flipkart.com/");
		WebElement searchBox = driver.findElement(By.xpath("//input[contains(@title,'Search')]"));
		String text = searchBox.getAttribute("placeholder");
		System.out.println("Text present in search box: " + text);
		searchBox.sendKeys("mobiles", Keys.ENTER);
		WebElement loginBtn = driver.findElement(By.xpath("//a[text()='Login']"));
		Rectangle properties = loginBtn.getRect();
		int height = properties.getHeight();
		int width = properties.getWidth();
		int x = properties.getX();
		int y = properties.getY();
		String color = loginBtn.getCssValue("color");
		System.out.println("Height of the login button: "+height);
		System.out.println("width of the login button: "+width);
		System.out.println("x-Co of the login button: "+x);
		System.out.println("y-Co of the login button: "+y);
		System.out.println("Colour of the login button: "+color);
		driver.close();
		
	}

}

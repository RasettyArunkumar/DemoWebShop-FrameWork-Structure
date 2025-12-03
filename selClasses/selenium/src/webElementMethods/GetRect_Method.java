package webElementMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetRect_Method {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		WebElement element = driver.findElement(By.xpath("//img[contains(@data-thumb,'images/thumbs/0000215.png')]"));
	Rectangle op = element.getRect();
	int height = op.getHeight();
	int width = op.getWidth();
	int x=op.getX();
	int y = op.getY();
	System.out.println("Height: "+height);
	System.out.println("width: "+width);
	System.out.println("X : "+x);
	System.out.println("y : "+y);
	driver.close();

	}

}

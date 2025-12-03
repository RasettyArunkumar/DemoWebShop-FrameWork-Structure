package webElementMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCssValue_Method {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		WebElement ele = driver.findElement(By.xpath("//img[contains(@alt,'Tricentis Demo Web Shop')]"));
		String color = ele.getCssValue("color");
		String textSize = ele.getCssValue("font-size");
		String decoration = ele.getCssValue("text-decoration");
		String fontFamily = ele.getCssValue("font-family");
		System.out.println("Color: " + color);
		System.out.println("Font Size: " + textSize);
		System.out.println("Text decoration: " + decoration);
		System.out.println("font Family: " + fontFamily);
		driver.close();
	}

}

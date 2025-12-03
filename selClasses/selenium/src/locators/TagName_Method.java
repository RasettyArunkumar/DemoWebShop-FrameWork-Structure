package locators;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagName_Method {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
	    List<WebElement> allImgs = driver.findElements(By.tagName("img"));
	    int imgsSize=allImgs.size();
       int linksSize=allLinks.size();
       System.out.println("No of links in the WebPage:"+linksSize);
       System.out.println("No of images in the WebPage:"+imgsSize);
	}

}

package xpath;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByContains {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("https://www.flipkart.com/");
	driver.findElement(By.xpath("//input[contains(@placeholder,'Search')]")).sendKeys("moblies");
	driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
	  List<WebElement> imgSize = driver.findElements(By.xpath("(//div[contains(@class,'tUxRFH')])[2]//img"));
	System.out.println("No of Images: "+imgSize.size());
	driver.close();
	
}
}

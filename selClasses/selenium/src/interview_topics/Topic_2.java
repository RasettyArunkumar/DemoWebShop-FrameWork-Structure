package interview_topics;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Topic_2 {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	JavascriptExecutor js=(JavascriptExecutor) driver;
	
 driver.get("https://demowebshop.tricentis.com/");
 js.executeScript("document.querySelector('.ico-login').click()", "");
 driver.switchTo().activeElement().sendKeys("mobile");
 
 String text=driver.switchTo().activeElement().getAttribute("value");
 System.out.println(text);
}
}
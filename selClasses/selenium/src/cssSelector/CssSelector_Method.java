package cssSelector;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector_Method {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	//driver.findElement(By.cssSelector("input[value='Vote']")).click();
	driver.findElement(By.cssSelector("input[value=Subscribe]")).click();
	String text = driver.findElement(By.xpath("//div[contains(text(),'Enter valid')]")).getText();
	System.out.println(text);
	driver.close();
}
}

package youTube;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AutoSuggestion {	
	
public static void main(String[] args) throws InterruptedException {
	ChromeOptions opt=new ChromeOptions();
	opt.addArguments("--incognito");
	WebDriver driver;
	driver=new ChromeDriver(opt);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get("https://www.google.com/");
	
	driver.findElement(By.cssSelector("#APjFqb")).sendKeys("sachin");
	Thread.sleep(2000);
	List<WebElement> allElements = driver.findElements(By.xpath("//div[@class='aajZCb']//li[@class='sbct PZPZlf sbre']"));
	
	int size=allElements.size();
	System.out.println(size);
	for(int i=1;i<=size;i++) {
		allElements.get(4).click();
	}

}
}

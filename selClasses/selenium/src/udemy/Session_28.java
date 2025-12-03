package udemy;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Session_28 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.xpath("//input[contains(@id,'search-input')]")).sendKeys("selenium");
		driver.findElement(By.xpath("//input[contains(@class,'search-button')]")).click();
		Thread.sleep(3000);
		List<WebElement> links = driver.findElements(By.xpath("//div[contains(text(),'Search results')]/..//a"));
		int linksCount=links.size();
		System.out.println("Total links count: "+linksCount);
		for(WebElement link:links) {
			link.click();
		}
		Set<String> allIds = driver.getWindowHandles();
		List<String> id=new ArrayList<String>(allIds);
	     for(int i=1;i<=linksCount;i++) {
	    	 Thread.sleep(2000);
	    	driver.switchTo().window(id.get(i));
	    	String title = driver.getTitle();
	    	System.out.println("window "+i+" : "+title);
	    	Thread.sleep(2000);
	    	if(!title.equals("Automation Testing Practice")) {
	    		driver.close();
	    	}
	     }
	     
		
	}

}

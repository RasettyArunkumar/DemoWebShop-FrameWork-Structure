package locators_Assignments;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_05 {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.get("https://www.flipkart.com/");
    
    Thread.sleep(3000);
    driver.findElement(By.xpath("//input[contains(@title,'Search for Products')]")).sendKeys("mobiles");
    
    Thread.sleep(3000);
    driver.findElement(By.xpath("//input[contains(@title,'Search for Products')]/../..//button")).click();
    
    Thread.sleep(3000);
    driver.findElement(By.xpath("//div[contains(text(),'Nothing Phone (3a) Pro ')]/../../..//div[contains(text(),'Bank Offer')]")).click();
    
    Thread.sleep(3000);
    switchToAnotherWin(driver);
    
    Thread.sleep(3000);
    driver.findElement(By.xpath("//button[text()='Buy Now']")).click();
    
    Thread.sleep(3000);
    driver.findElement(By.xpath("//input[@type='text']")).sendKeys("0000000000");
    
    Thread.sleep(3000);
    driver.findElement(By.xpath("//button[@type='submit']")).click();
    
    Thread.sleep(3000);
    String text = driver.findElement(By.xpath("//span[contains(text(),'enter valid Email ID')]")).getText();
    System.out.println("Mobile Number Invalid text: "+text);
   
   Thread.sleep(3000);
   driver.close();
   Thread.sleep(3000);
   driver.quit();
	}
	
	
	//method to switch to another window
public static void switchToAnotherWin(WebDriver driver) {
String pId = driver.getWindowHandle();
Set<String> allIds = driver.getWindowHandles();
for(String id:allIds) {
	if(!id.equals(pId)) {
		driver.switchTo().window(id);
		String title = driver.getTitle();
	    System.out.println("Successfully Switched To: "+title);
	}
	}
}
}


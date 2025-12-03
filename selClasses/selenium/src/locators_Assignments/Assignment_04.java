package locators_Assignments;

import java.time.Duration;
import java.util.Set;

import org.bouncycastle.crypto.prng.drbg.DualECPoints;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_04 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.get("https://www.instagram.com/");
		Thread.sleep(15000);
		
		driver.findElement(By.xpath("//span[contains(text(),'Articles')]")).click();
		Thread.sleep(10000);
		
		directSwitch(driver);
		
		String metaTitle = driver.getTitle();
		System.out.println(metaTitle);
		
		Thread.sleep(7000);
		int imgCount = driver.findElements(By.tagName("img")).size();
		System.out.println("Count Of Images: "+imgCount);
	
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[contains(text(),'Create')]")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//span[contains(text(),'Log in')])[4]")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[contains(text(),'email address')]")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@inputmode='email']")).sendKeys("Dummy@gmail.com");
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text()='Next']")).click();
		
		Thread.sleep(5000);
		
		driver.close();
		Thread.sleep(3000);
		driver.quit();
	}
	public static void directSwitch(WebDriver driver) {
		String pId = driver.getWindowHandle();
		Set<String> allIds = driver.getWindowHandles();
		for(String id:allIds) {
			if(!id.equals(pId)) {
				driver.switchTo().window(id);
				break;
			}
		}
	}
	
	public static void switchToChild(WebDriver driver,String childUrl) {	
		Set<String> allIds = driver.getWindowHandles();
		for(String id:allIds) {
			driver.switchTo().window(id);
			String cuUrl = driver.getCurrentUrl();
			if(cuUrl.contains(childUrl)) {
				driver.switchTo().window(childUrl);
				break;
			}
		}
	}

}

package locators_Assignments;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_03 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.redbus.in/");
		String title = driver.getTitle();
		System.out.println(title);
		if(title.contains("redBus")){
			
			//driver.findElement(By.xpath("//span[text()='Live train status']")).click();
						
			driver.findElement(By.xpath("//span[text()='Train tickets']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[contains(@aria-label,'Close Bottom Sheet')]")).click();
			Thread.sleep(3000);
			driver.findElement(By.xpath("//div[text()='Account']")).click();
			Thread.sleep(3000);
			driver.findElement(By.xpath("//button[text()='Log in']")).click();
			Thread.sleep(3000);
			driver.findElement(By.xpath("//input[@inputmode='numeric']")).sendKeys("7899334321");
			System.out.println("manually checking recaptcha checkbox.............!");
			Thread.sleep(7000);
			driver.findElement(By.xpath("//button[text()='Generate OTP']")).click();
			Thread.sleep(2000);
			String otpText = driver.findElement(By.xpath("//h4[contains(text(),'Enter the OTP ')]")).getText();
			System.out.println(otpText);
		}else {
			System.out.println("Welcome page is not displayed");
		}
		
       driver.close();
	}

}

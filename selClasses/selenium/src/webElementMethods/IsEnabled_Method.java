package webElementMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabled_Method {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.instagram.com/");
	Thread.sleep(2000);
	
	WebElement login = driver.findElement(By.xpath("//button[@type='submit']"));
	boolean res=login.isEnabled();
	System.out.println("Login btn IsEnabled: "+res);
	
	driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Arun");
	WebElement pwd = driver.findElement(By.xpath("//input[@name='password']"));
	pwd.sendKeys("arun123");
	
	boolean res1=login.isEnabled();
	System.out.println("Login btn IsEnabled: "+res1);
	
	WebElement show = driver.findElement(By.xpath("//button[text()='Show']"));
	boolean res3 = show.isEnabled();
	System.out.println("Show btn IsEnabed: "+res3);
	
	driver.close();

	}

}

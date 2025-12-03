package popups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload_Popup {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get("https://www.naukri.com/registration/createAccount");
	driver.findElement(By.cssSelector(".textWrap")).click();
	Thread.sleep(2000);
//	driver.findElement(By.xpath("//button[text()='Upload Resume']")).click();
	driver.findElement(By.cssSelector("#resumeUpload")).sendKeys("C:/Users/HP/Documents/array.pdf");
	
}
}

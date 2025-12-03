package popups_Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenDivision_Popups {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demoapps.qspiders.com/ui/hidden?sublist=0");
		driver.findElement(By.xpath("//button[contains(text(),'Add Customer')]")).click();
		driver.findElement(By.id("customerName")).sendKeys("Arun");
		driver.findElement(By.id("message")).sendKeys("this is arun automation engineer");
		
		driver.findElement(By.xpath("//button[contains(text(),'Submit')]")).submit();

	}

}

package mouseActions_Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment_02 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
    //enter the login details click on eye icon and hold password should be visible
		
		driver.get("https://yonobusiness.sbi.bank.in/");

		driver.findElement(By.id("dropdownBasic2")).click();

		driver.findElement(By.id("loginOfmenu")).click();

		WebElement userName = driver.findElement(By.id("userName"));
		Actions a = new Actions(driver);
		a.click(userName).sendKeys("Selenium").perform();

		WebElement pwd = driver.findElement(By.id("password"));
		a.click(pwd).sendKeys("Sel123").perform();
		WebElement eyeIcon = driver.findElement(By.xpath("//button[contains(@tabindex,'0')]"));
		Thread.sleep(2000);
		 a.clickAndHold(eyeIcon).perform();
		
	}

}

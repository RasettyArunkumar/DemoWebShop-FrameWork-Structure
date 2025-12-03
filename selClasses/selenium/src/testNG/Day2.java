package testNG;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Day2 {
	WebDriver driver;
	@Test(priority = 2 ,invocationCount = 2)
	public void login() {
		driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		Reporter.log("login successfull",true);
	}
	@Test(priority=1,invocationCount = 4)
	public void register() {
		driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		Reporter.log("register successfull",true);
	}
	
	
	
}

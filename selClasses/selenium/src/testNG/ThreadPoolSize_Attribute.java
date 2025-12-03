package testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ThreadPoolSize_Attribute {
	WebDriver driver;
	@Test(priority = 2 ,invocationCount = 2)
	public void login() {
		driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		Reporter.log("login successfull",true);
	}
	@Test(priority=1,invocationCount = 4,threadPoolSize=4,enabled=false)
	public void register() {
		driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		Reporter.log("register successfull",true);
	}
}

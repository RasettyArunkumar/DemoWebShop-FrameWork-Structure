package dataprovider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class LearnDataProvider2 {

	@Test(dataProvider = "getData",dataProviderClass = DemoDataProvider.class)
	void testLogin(String un,String pwd) {
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--headless=new");
		WebDriver driver=new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.id("user-name")).sendKeys(un);
		driver.findElement(By.id("password")).sendKeys(pwd);
		
		driver.findElement(By.id("login-button")).click();
		
		driver.quit();
	}
	
	
}

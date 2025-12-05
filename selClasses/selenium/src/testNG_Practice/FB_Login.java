package testNG_Practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class FB_Login {
	public static WebDriver driver;
	@BeforeClass
	@Parameters("Browser")
	public void openBrowser(String br) {
	
		switch(br.toLowerCase()) {
		
		case "chrome" : driver=new ChromeDriver();break;
		case "edge" : driver=new EdgeDriver();break;
		case "firefox":driver=new FirefoxDriver();
		default :System.out.println("invalid browser name");return;
	
		
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.facebook.com/");
	}
	
	@Test
	public void loginTest() {
		FB_Pom fb=new FB_Pom(driver);
		fb.enterLoginData("arun123@gmail.com", "1234$$");
	}
	@AfterClass
	public void closeBrowser() throws InterruptedException {
		Thread.sleep(4000);
		driver.quit();
	}
}

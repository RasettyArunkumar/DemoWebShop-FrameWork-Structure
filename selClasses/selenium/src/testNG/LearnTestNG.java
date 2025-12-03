package testNG;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LearnTestNG {
	
	WebDriver driver;
	@Test
	public void demo() {
		Reporter.log("Welcome to testNG",true);
	}
	 
		@BeforeClass
		public void launch() {
			driver=new ChromeDriver();
			driver.get("https://www.amazon.in/");
			driver.manage().window().maximize();
		}
		
		@AfterClass
		public void closing() {
			driver.quit();
		}
	
	
}

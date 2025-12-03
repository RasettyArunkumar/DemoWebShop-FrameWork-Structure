package pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WelcomePageDriver {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get("https://demowebshop.tricentis.com/");
	
	DemoWelcomePage dwp=new DemoWelcomePage(driver);
	dwp.getRegister().click();
	dwp.getFname().sendKeys("Arun");
	dwp.getLname().sendKeys("Kumar");
	
}
}

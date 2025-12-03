package practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class PracticeBaseClass {
public 	WebDriver driver;
	
@BeforeTest(groups = {"launch"})
@Parameters({"browser"})
public void launch(String br) {
	 if(br.contains("chrome")) {
		 driver=new ChromeDriver();
	 }else if(br.contains("edge")) {
		 driver=new EdgeDriver();
	 }else if(br.contains("firefox")) {
		 driver=new FirefoxDriver();
	 }else {
		 Reporter.log("browser not matched...!",true);
	 }
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 driver.get("https://demowebshop.tricentis.com/");
Reporter.log("browser launched",true);
}

@AfterTest(groups = {"launch"})
public void tearDown() {
	Reporter.log("browser closedS",true);
	driver.quit();
}

@BeforeMethod(groups = {"launch"})
public void login() {
	Reporter.log("login successful",true);
}

@AfterMethod(groups = {"launch"})
public void logout() {
	Reporter.log("logout successful",true);
}
}

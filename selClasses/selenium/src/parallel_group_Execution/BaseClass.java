package parallel_group_Execution;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class BaseClass {
	public  WebDriver driver;
	
	@BeforeTest(groups = {"smoke","Regression"})
	@Parameters({"Browser"})
	public void launch(String br) {
		
		ChromeOptions copt=new ChromeOptions();
		copt.addArguments("--incognito");
		EdgeOptions eopt=new EdgeOptions();
		eopt.addArguments("--incognito");
		FirefoxOptions fopt=new FirefoxOptions();
		fopt.addArguments("--incognito");
		
		
		switch(br.toLowerCase()) {
		case "chrome":driver=new ChromeDriver(copt);break;
		case "edge":driver=new EdgeDriver();break;
		case "firefox":driver=new FirefoxDriver();break;
		default:System.out.println("invalid browser name.....!");return;
		}
		
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demowebshop.tricentis.com/");
		Reporter.log("browser launched..!", true);
	}

	@AfterTest(groups = {"smoke","Regression"})
	public void shutDown() {
		driver.quit();
		Reporter.log("browser is closed.......!", true);
	}

	@BeforeMethod(groups = {"smoke","Regression"})
	public void login() {
		driver.findElement(By.partialLinkText("Log in")).click();
		driver.findElement(By.cssSelector(".email")).sendKeys("admin123@email.com");
		driver.findElement(By.id("Password")).sendKeys("12345678");
		driver.findElement(By.className("login-button")).click();
		Reporter.log("login successfull......!", true);
	}

	@AfterMethod(groups = {"smoke","Regression"})
	public void logout() {
		driver.findElement(By.className("ico-logout")).click();
		Reporter.log("logout successfull......!", true);
	}

}

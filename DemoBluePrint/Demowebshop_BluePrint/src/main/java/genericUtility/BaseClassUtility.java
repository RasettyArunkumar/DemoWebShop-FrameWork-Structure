package genericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import object_Repository.DashBoardPage;
import object_Repository.HomePage;
import object_Repository.LoginPage;

public class BaseClassUtility {

	public static WebDriver driver;
	
	
	public static ExtentSparkReporter spark;
	public static ExtentReports eReport;
	public static ExtentTest test;
	
	JavaUtility jutil=new JavaUtility();
	WebDriverUtility wutil=new WebDriverUtility();
	FileUtility futil=new FileUtility();
	
	
	@BeforeSuite
	public void reportConfiguration() {
		
		spark=new ExtentSparkReporter("./HTML_reports/ExtentReport_"+jutil.getSystemTime()+".html");
		eReport=new ExtentReports();
		eReport.attachReporter(spark);
		
	}
	
	@BeforeClass
	public void openBrowser() {
		driver=new ChromeDriver();
		wutil.maximize(driver);
		wutil.implicitWait(driver, 10);
		
		try {
			driver.get(futil.getDataFromProperty("url"));
		} catch (IOException e) {e.printStackTrace();}
	}
	
	@BeforeMethod
	public void logIn() throws IOException {
		DashBoardPage dbp=new DashBoardPage(driver);
		dbp.clickLoginLink();
		
		LoginPage lp=new LoginPage(driver);
		lp.enterLoginData();
	}
	
	@AfterMethod
	public void logOut() {
		HomePage hp=new HomePage(driver);
		hp.clickLogOutLink();
		
	}
	
	@AfterClass
	public void closeBrowser() {
		driver.quit();
	}
	
	@AfterSuite
	public void reportBackup() {
		eReport.flush();
	}
	
	
}

package javaScriptExecutor;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Launching {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	//driver.get("https://demoapps.qspiders.com/");
	JavascriptExecutor js=(JavascriptExecutor) driver;
	js.executeScript("window.location='https://demoapps.qspiders.com/'");
}
}

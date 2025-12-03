package javaScriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Debugging {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
	
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.location='https://demoapps.qspiders.com/'");
		WebElement heading = driver.findElement(By.xpath("//p[text()='UI Testing Concepts']"));
		
	js.executeScript("arguments[0].style.border='3px solid red'",heading);
		

	}

}

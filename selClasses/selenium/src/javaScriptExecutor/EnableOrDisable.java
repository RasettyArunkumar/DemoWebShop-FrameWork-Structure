package javaScriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EnableOrDisable {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
	
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.location='https://demoapps.qspiders.com/ui/radio?sublist=0'");
		Thread.sleep(2000);
		WebElement radio = driver.findElement(By.id("Attended"));
		
	js.executeScript("arguments[0].disabled=false",radio);

	}

}

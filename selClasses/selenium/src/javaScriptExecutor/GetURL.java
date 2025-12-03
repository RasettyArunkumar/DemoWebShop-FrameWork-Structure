package javaScriptExecutor;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetURL {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
	
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.location='https://demoapps.qspiders.com/'");
		String url = (String)js.executeScript("return document.URL");
		System.out.println(url);

	}

}

package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollToSpecificElement {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
	WebElement	element=driver.findElement(By.xpath("//h3[text()='Customer service']"));
	JavascriptExecutor js=(JavascriptExecutor) driver;
	//js.executeScript("arguments[0].scrollIntoView(true)", element);
	js.executeScript("arguments[0].scrollIntoView(false)", element);
	}

}

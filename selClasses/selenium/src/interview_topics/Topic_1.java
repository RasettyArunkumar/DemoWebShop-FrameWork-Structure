package interview_topics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Topic_1 {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	JavascriptExecutor js=(JavascriptExecutor) driver;
	js.executeScript("window.location='https://www.flipkart.com'");
	
	

	js.executeScript(" document.querySelector('.Pke_EE').value='mobile';");
	
	String title = (String)js.executeScript("return document.title");
	
	System.out.println(title);
	
	String url=(String) js.executeScript("return document.URL");
	System.out.println(url);
	
	//js.executeScript("window.scrollBy(0,5000)", "");
	//js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	
	Actions act=new Actions(driver);
	act.scrollByAmount(0, 500).perform();
	
	WebElement iphone = driver.findElement(By.xpath("//div[text()='Apple iPhone 16']"));
	js.executeScript("arguments[0].scrollIntoView(true)", iphone);

	js.executeScript("window.scrollBy(0,500)");
	
	js.executeScript("arguments[0].style.border='3px solid red'", iphone);
	
	WebElement search = driver.findElement(By.name("q"));
	js.executeScript("arguments[0].disabled=true", search);
	//search.sendKeys("mob");
	
	js.executeScript("document.body.style.zoom='200%'", "");
	//js.executeScript("alert('hello')");
	
	
	

	
			
}
}

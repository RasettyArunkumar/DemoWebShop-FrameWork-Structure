package locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkText_Method {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys(";alkja");
		driver.findElement(By.id("pass")).sendKeys("12345");
		driver.findElement(By.name("login")).click();
	String text = driver.findElement(By.xpath("//div[starts-with(text(),'The email address')]")).getText();
	System.out.println(text);
	if(text.contains("The email address or mobile number you entered isn't connected to an account. Find your account and log in.")) {
		driver.findElement(By.linkText("Forgotten password?")).click();
	}

	}

}

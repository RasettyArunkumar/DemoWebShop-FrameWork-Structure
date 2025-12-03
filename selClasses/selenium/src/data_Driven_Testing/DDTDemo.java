package data_Driven_Testing;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DDTDemo {
public static void main(String[] args) throws IOException {
	FileInputStream file = new FileInputStream(System.getProperty("user.dir") + "/TestData/DDTDemo1.properties");

	Properties prop = new Properties();
	prop.load(file);
	String url = prop.getProperty("url");
	String email = prop.getProperty("email");
	String password = prop.getProperty("password");
	String btn = prop.getProperty("button");
	String login=prop.getProperty("login");
	String emailId = prop.getProperty("emailId");
	String pwdId = prop.getProperty("pwdId");
	System.out.println(url);

	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	driver.get(url);

	driver.findElement(By.xpath(login)).click();
	
	driver.findElement(By.id(emailId)).sendKeys(email);
	driver.findElement(By.id(pwdId)).sendKeys(password);
	driver.findElement(By.xpath(btn)).click();
}
}

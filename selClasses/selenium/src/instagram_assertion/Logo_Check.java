package instagram_assertion;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import graphql.Assert;

public class Logo_Check {
	WebDriver driver;

	@BeforeClass
	void launch() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.instagram.com/");
	}

	@Test
	void btnTest() {
		boolean btn = driver.findElement(By.xpath("//button[@type='submit']")).isEnabled();
		Assert.assertTrue(btn);

	}

	@AfterClass
	void shutDown() {
		driver.quit();
	}
}

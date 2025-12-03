package mouseActions_Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleException {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	driver.get("https://www.amazon.in/");
	
	WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
	search.sendKeys("moblie");
	driver.navigate().refresh();

	try {
		search.sendKeys("hello");
	}
	catch (StaleElementReferenceException e) {
		search = driver.findElement(By.id("twotabsearchtextbox"));
		search.sendKeys("hello");
	}
}
}

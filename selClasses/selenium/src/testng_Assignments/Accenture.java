package testng_Assignments;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Accenture {
	WebDriver driver;
@Test
public void launch() {
	driver=new ChromeDriver();
	driver.get("https://www.accenture.com/");
}
}

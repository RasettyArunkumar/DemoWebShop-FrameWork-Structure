package batch_Execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Kawasakhi {
	WebDriver driver;

	@Test
	public void launch() {
		driver=new ChromeDriver();
		driver.get("https://www.kawasaki-india.com/");
	}
}

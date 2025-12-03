package batch_Execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Yamaha {
	WebDriver driver;

	@Test
	public void launch() {
		driver=new ChromeDriver();
		driver.get("https://www.yamaha-motor-india.com/");
	}
}

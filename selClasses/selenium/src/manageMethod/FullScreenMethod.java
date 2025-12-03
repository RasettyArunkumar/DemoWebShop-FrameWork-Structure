package manageMethod;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FullScreenMethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().fullscreen();
		Thread.sleep(5000);
		driver.get("https://www.flipkart.com/");
		

	}

}

package webDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandle_Method {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		String windowId = driver.getWindowHandle();
         System.out.println("ID: "+windowId);
         Thread.sleep(3000);
         driver.close();
	}

}

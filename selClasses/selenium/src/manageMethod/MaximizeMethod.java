package manageMethod;

import java.awt.Window;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.chrome.ChromeDriver;

public class MaximizeMethod {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
	  driver.manage().window().maximize();
		driver.get("https://www.hotstar.com/in/home");
	  driver.close();
  

	}

}

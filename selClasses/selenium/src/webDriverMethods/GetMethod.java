package webDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethod {
public static void main(String[] args) throws InterruptedException {
 WebDriver driver=new ChromeDriver();
 driver.get("https://www.hotstar.com/in/home");
 driver.manage().window().maximize();
 Thread.sleep(5);
 driver.close();
}
}

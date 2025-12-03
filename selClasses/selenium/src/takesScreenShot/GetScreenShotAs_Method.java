package takesScreenShot;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class GetScreenShotAs_Method {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	TakesScreenshot ts=(TakesScreenshot)driver;
	ts.getScreenshotAs(OutputType.FILE);
}
}

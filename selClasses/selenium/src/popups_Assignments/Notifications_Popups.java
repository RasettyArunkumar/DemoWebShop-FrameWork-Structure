package popups_Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Notifications_Popups {

	public static void main(String[] args) {
		ChromeOptions opt=new ChromeOptions();
	//opt.addArguments("--disable-notifications");
		//opt.addArguments("--incognito");
		//opt.addArguments("--headless");
		//opt.addArguments("--start-maximized");
		//opt.addArguments("--start-fullscreen");
		//opt.setAcceptInsecureCerts(true);
		opt.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
				
		WebDriver driver=new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demoapps.qspiders.com/ui/browserNot?sublist=0");
		driver.findElement(By.id("browNotButton")).click();

	}

}

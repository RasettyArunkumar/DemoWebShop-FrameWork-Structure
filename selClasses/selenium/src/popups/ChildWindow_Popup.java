package popups;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChildWindow_Popup {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions opt=new ChromeOptions();
		opt.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
		WebDriver driver = new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demoapps.qspiders.com/ui/browser/multipleWindow?sublist=2");
		String parentId = driver.getWindowHandle();
		driver.findElement(By.xpath("//button[text()='Shop Now']")).click();
		Set<String> allIds = driver.getWindowHandles();

		for (String id : allIds) {
			driver.switchTo().window(id);
			String title = driver.getTitle();
			Thread.sleep(1000);
			if (!parentId.equals(id)) {
				System.out.println("child window ids: " + driver.getTitle());

			} 
			if (title.contains("Luxury Watch")) {
				
				driver.close();
				
			}
			

		}

	}

}

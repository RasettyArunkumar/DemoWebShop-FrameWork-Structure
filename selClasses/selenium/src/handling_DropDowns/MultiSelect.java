package handling_DropDowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelect {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("file:///C:/Users/HP/Desktop/dropdowns.html");
		WebElement loc = driver.findElement(By.id("location"));
		Select s = new Select(loc);
		Thread.sleep(1000);
		s.selectByIndex(2);
		Thread.sleep(1000);
		s.selectByValue("4");
		Thread.sleep(1000);
		s.selectByVisibleText("Kadapa");
		Thread.sleep(1000);
		s.deselectAll();
		List<WebElement> allOpts = s.getOptions();
		for(WebElement opt:allOpts) {
			System.out.println(opt.getText());
		}
		System.out.println("Size: "+allOpts.size());
		boolean res = s.isMultiple();
		driver.quit();
		System.out.println(res);
	}

}

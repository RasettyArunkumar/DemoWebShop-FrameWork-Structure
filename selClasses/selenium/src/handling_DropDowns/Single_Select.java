package handling_DropDowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Single_Select {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("file:///C:/Users/HP/Desktop/dropdowns.html");
		WebElement city = driver.findElement(By.id("city"));
		Select sel=new Select(city);
		Thread.sleep(2000);
		sel.selectByIndex(3);
		Thread.sleep(2000);
		sel.selectByValue("5");
		Thread.sleep(2000);
		sel.selectByVisibleText("BTM");
		
		
		WebElement loc = driver.findElement(By.id("Location"));
		Select s=new Select(loc);
		s.selectByIndex(2);
		Thread.sleep(2000);
		s.selectByValue("6");
		Thread.sleep(2000);
		s.selectByVisibleText("Kadapa");
		Thread.sleep(2000);
		s.deselectByValue("6");
		Thread.sleep(2000);
		s.deselectByIndex(4);
		Thread.sleep(2000);
		s.deselectAll();
		

	}

}

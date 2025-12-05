package genericUtility;

import java.io.File;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class WebDriverUtility {

	public void maximize(WebDriver driver) {
		driver.manage().window().maximize();
	}

	public void switchToWindowsURL(WebDriver driver, String url) {
		Set<String> allWindowIds = driver.getWindowHandles();

		for (String id : allWindowIds) {
			driver.switchTo().window(id);
			if (driver.getCurrentUrl().contains(url)) {
				break;
			}
		}
	}
	
	public void switchToWindowsTitle(WebDriver driver,String title) {
		Set<String> allWindowIds = driver.getWindowHandles();

		for (String id : allWindowIds) {
			driver.switchTo().window(id);
			if (driver.getCurrentUrl().contains(title)) {
				break;
			}
		}
	}
	
	
	public void mouseHover(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
	}
	
	public void scrollToElement(WebDriver driver,WebElement element) {
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		
		/*Actions act=new Actions(driver);
		act.scrollToElement(element).perform();*/
	}
	
	
	
	public void getScreenshot(WebDriver driver) {
		
		JavaUtility jutil=new JavaUtility();
		
		TakesScreenshot ts=(TakesScreenshot) driver;
		
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("./Screenshots/"+jutil.getSystemTime()+".png");
		try {
		FileHandler.copy(temp, dest);
		}catch(Exception e) {}
	}
	
	public void selectDropdown(WebElement element,int index) {
		Select sel=new Select(element);
		sel.selectByIndex(index);
	}
	
	public void selectDropdown(WebElement element,String value) {
		Select sel=new Select(element);
		sel.selectByValue(value);
	}
	
	public void selectDropdown(String visible,WebElement element) {
		Select sel=new Select(element);
		sel.selectByVisibleText(visible);
	}
	
	public void switchToFrame(WebDriver driver,int index) {
		driver.switchTo().frame(index);
	}
	
	public void switchToFrame(WebDriver driver,String id_name) {
		driver.switchTo().frame(id_name);
	}
	
	public void switchToFrame(WebDriver driver,WebElement iframeAddress) {
		driver.switchTo().frame(iframeAddress);
	}
	
	public void implicitWait(WebDriver driver,int index) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(index));
	}
}

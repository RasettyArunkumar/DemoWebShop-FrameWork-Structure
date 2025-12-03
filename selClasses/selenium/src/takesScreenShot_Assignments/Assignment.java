package takesScreenShot_Assignments;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Assignment {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		String time = LocalDateTime.now().toString().replace(":", "-");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.abhibus.com/");

		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1000)");

		TakesScreenshot ts = (TakesScreenshot) driver;
		Thread.sleep(2000);
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./ScreenShots/abhibusHomePage" + time + ".png");
		FileHandler.copy(temp, dest);

		WebElement element = driver.findElement(By.xpath("//a[contains(text(),'Hyderabad to Bangalore')]"));
		Thread.sleep(2000);
		js.executeScript("arguments[0].scrollIntoView(true)", element);

		element.click();
		Thread.sleep(2000);

		File hydToBnglr_temp = ts.getScreenshotAs(OutputType.FILE);
		File hydToBnglr_dest = new File("./ScreenShots/HydToBnglr" + time + ".png");
		FileHandler.copy(hydToBnglr_temp, hydToBnglr_dest);

		Thread.sleep(2000);
		driver.close();

	}

}

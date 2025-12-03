package takesScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WebElementScreenShot {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		String time = LocalDateTime.now().toString().replace(":", "-");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
		// WebElement mobile=driver.findElement(By.xpath("//div[contains(text(),'realme
		// P4 5G')]/../..//img"));
		WebElement logo = driver.findElement(By.xpath("//img[contains(@src,'fkheaderlogo_exploreplus')]"));
		// File temp = mobile.getScreenshotAs(OutputType.FILE);
		File temp = logo.getScreenshotAs(OutputType.FILE);
		File dest = new File("./ScreenShots/poco" + time + ".png");
		FileHandler.copy(temp, dest);
	}

}

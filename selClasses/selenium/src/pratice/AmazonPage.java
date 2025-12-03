package pratice;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import javax.imageio.ImageIO;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonPage {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://www.amazon.in/");

		String time = LocalDateTime.now().toString().replace(":", "-");

		AmazonPom ap = new AmazonPom(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		Thread.sleep(2000);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		System.out.println(ap.getImages().size());
		int count=0;
		for (int i = 0; i < ap.getImages().size(); i++) {
			
			WebElement ele = ap.getImages().get(i);
			
			wait.until(ExpectedConditions.visibilityOf(ele));
			
			File temp = ele.getScreenshotAs(OutputType.FILE);
			File dest = new File("./AmazonScreenShots/" + count + ".png");
			FileHandler.copy(temp, dest);
			count++;
			
			
		}
		System.out.println(count);
	}

}

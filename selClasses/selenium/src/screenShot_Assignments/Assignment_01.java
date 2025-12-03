package screenShot_Assignments;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Assignment_01 {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.redbus.in/");
		boolean homePage = driver.findElement(By.xpath("//div[@id='root']")).isDisplayed();
		System.out.println("Welcome page is diplayed: " + homePage);
		driver.findElement(By.xpath("//span[text()='Train tickets']")).click();
		driver.navigate().to("https://www.redbus.in/railways");
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		String time = LocalDateTime.now().toString().replace(":", "-");
		File dest = new File("./ScreenShots/bookings" + time + ".png");
		FileHandler.copy(temp, dest);
		System.out.println("Screenshot taken Successfully....!");
		driver.close();

	}

}

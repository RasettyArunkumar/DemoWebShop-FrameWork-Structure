package ownMethods;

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

public class Practice2 {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.dell.com/");
		WebElement demo = driver.findElement(By.xpath("(//span[text()='Contact Us'])[3]"));
		
		//TakesScreenshot ts=(TakesScreenshot) driver;
		String time = LocalDateTime.now().toString().replace(":", "-");
  File temp = demo.getScreenshotAs(OutputType.FILE);
  File dest=new File("./ScreenShots/dell"+time+".png");
  FileHandler.copy(temp, dest);
	}

}

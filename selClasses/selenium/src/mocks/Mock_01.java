package mocks;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Mock_01 {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://demo.vtiger.com/vtigercrm/");

		WebElement userName = driver.findElement(By.xpath("//input[@id='username']"));
		userName.clear();
		userName.sendKeys("Rasetty Arun Kumar");

		WebElement pwd = driver.findElement(By.xpath("//input[@id='password']"));
		pwd.clear();
		pwd.sendKeys("Arun123");

		WebElement signInBtn = driver.findElement(By.xpath("//button[contains(text(),'Sign')]"));

		// Using submit()
		// signInBtn.submit();

		// Using javascriptExecutor
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", signInBtn);

		WebElement errorMsg = driver.findElement(By.xpath("//span[contains(@id,'validationMessage')]"));
		
		System.out.println("Color of error Message: "+errorMsg.getCssValue("color"));
		

		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");

		driver.findElement(By.linkText("Vtiger")).click();

		Set<String> ids = driver.getWindowHandles();
		List<String> listId = new ArrayList<String>(ids);
		String parentId = listId.get(0);
		String childId = listId.get(1);
		
		//Switching to another window
		driver.switchTo().window(childId);

		WebElement training = driver.findElement(By.xpath("//a[contains(text(),'Training') and @class='display-6 text-reset']"));
		
		//Using javaScriptExecutor
		js.executeScript("arguments[0].click()", training);
		
		//Using timestamp
		String time = LocalDateTime.now().toString().replace(":", "-");
		
		TakesScreenshot ts=(TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("./ScreenShots/Vtiger"+time+".png");
		
		//org.openqa.selenium.io.FileHandler.copy(temp, dest);
		
		temp.renameTo(dest);
		
		WebElement price = driver.findElement(By.xpath("//table//tbody//tr[1]//td[2]"));
		
		System.out.println("training price : "+price.getText());
	String pri = price.getText();
	String[] splitted = pri.split(" ");
	for(String split:splitted) {
		System.out.println(split);
	}
	String trimmed = splitted[1].trim();
	System.out.println("price: "+trimmed);
		
		driver.quit();

	}

}

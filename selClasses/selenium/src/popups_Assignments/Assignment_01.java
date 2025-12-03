package popups_Assignments;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment_01 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://demo.automationtesting.in/Register.html");

		WebElement switchto = driver.findElement(By.partialLinkText("SwitchTo"));
		Actions act = new Actions(driver);
		
		Thread.sleep(1000);
		
		act.moveToElement(switchto).perform();
		
		Thread.sleep(1000);
		
		WebElement alerts = driver.findElement(By.partialLinkText("Alerts"));
		act.moveToElement(alerts).click().perform();
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//button[@onclick='alertbox()']")).click();

		Alert alert = driver.switchTo().alert();
		System.out.println("Text of the Alert: " + alert.getText());
		alert.accept();

		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//a[@href='#CancelTab']")).click();
		driver.findElement(By.xpath("//button[@onclick='confirmbox()']")).click();
		alert.dismiss();
		System.out.println("Text after click cancel button: " + driver.findElement(By.cssSelector("#demo")).getText());
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//a[@href='#Textbox']")).click();
		driver.findElement(By.xpath("//button[@onclick='promptbox()']")).click();
		alert.sendKeys("");
		Thread.sleep(1000);
		alert.sendKeys(" \"Selenium assignment\" ");
		Thread.sleep(1000);
		
		alert.accept();
		System.out.println("Text after entering in prompt Alert: "+driver.findElement(By.cssSelector("#demo1")).getText());
		
		Thread.sleep(1000);
		driver.close();

	}

}

package udemy;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Lec_43 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.xpath("//a[contains(text(),'Forgot')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Reset Login']")).click();
		String password=getPassword(driver);
		driver.findElement(By.cssSelector("button[class='go-to-login-btn']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='inputUsername']")).sendKeys("Rahul");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
		driver.findElement(By.xpath("//button[contains(@class,'submit ')]")).click();

	}
	public static String getPassword(WebDriver driver) {
		String text = driver.findElement(By.xpath("//p[@class='infoMsg']")).getText();
		String[] passArray1 = text.split("'");
		String actualPass = passArray1[1].split("'")[0];
		return actualPass;
	}

}

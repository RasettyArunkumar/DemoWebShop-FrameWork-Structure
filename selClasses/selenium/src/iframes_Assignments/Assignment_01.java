package iframes_Assignments;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_01 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		/*
		 * driver.get("https://demoapps.qspiders.com/");
		 * 
		 * driver.findElement(By.xpath("//a//p[contains(text(),'UI Testing')]")).click();
		 * 
		 * 
		 * WebElement frame =
		 * driver.findElement(By.xpath("//section[text()='Frames']"));
		 * JavascriptExecutor js = (JavascriptExecutor) driver;
		 * js.executeScript("arguments[0].scrollIntoView(true)", frame);
		 * 
		 * frame.click();
		 * 
		 * driver.findElement(By.xpath("//section[text()='iframes']")).click();
		 * 
		 * driver.findElement(By.xpath("//a[text()='Nested iframe']")).click();
		 */

		driver.get("https://demoapps.qspiders.com/ui/frames/nested?sublist=1");

		WebElement frame1 = driver.findElement(By.xpath("//iframe[@class='w-full h-96']"));
		driver.switchTo().frame(frame1);

		List<WebElement> details = driver.findElements(By.xpath("//div[@class='form_container']//p[@class='para']"));
		String mail = details.get(0).getText();
		String pwd = details.get(1).getText();
		String cpwd=details.get(2).getText();
		
		System.out.println("Mail: "+mail+"\n"+"Password: "+pwd+"\n"+"Confirm password: "+cpwd);
		
		WebElement signUp = driver.findElement(By.xpath("//div[@class='form_container']//iframe"));
		driver.switchTo().frame(signUp);
		driver.findElement(By.id("email")).sendKeys(mail);
		driver.findElement(By.id("password")).sendKeys(pwd);
		driver.findElement(By.id("confirm-password")).sendKeys(cpwd);
		

	}

}

package iframes_Assignments;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_02 {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get("https://demoapps.qspiders.com/ui/frames/nestedWithMultiple?sublist=3");
	
	WebElement mainFrame = driver.findElement(By.xpath("//iframe[@class='w-full h-96']"));
	driver.switchTo().frame(mainFrame);
	
	List<WebElement> details = driver.findElements(By.xpath("//div[@class='form_container']//p[@class='para']"));
	String mail = details.get(0).getText();
	String pwd = details.get(1).getText();
	String cpwd=details.get(2).getText();
	
	System.out.println("Mail: "+mail+"\n"+"Password: "+pwd+"\n"+"Confirm password: "+cpwd);
	
	//switching to Login frame
	WebElement loginFrame = driver.findElement(By.xpath("//div[@class='form_container']//iframe"));
	driver.switchTo().frame(loginFrame);
	
	WebElement mailFrame = driver.findElement(By.xpath("//h2[text()='Login']/..//iframe"));
	driver.switchTo().frame(mailFrame);
	driver.findElement(By.id("email")).sendKeys(mail);
	
	driver.switchTo().parentFrame();
	
	WebElement pwdFrame = driver.findElement(By.xpath("(//h2/..//iframe)[2]"));
	driver.switchTo().frame(pwdFrame);
	driver.findElement(By.id("password")).sendKeys(pwd);
	
	driver.switchTo().parentFrame();
	
	WebElement confirmFrame = driver.findElement(By.xpath("(//h2/..//iframe)[3]"));
	driver.switchTo().frame(confirmFrame);
	driver.findElement(By.id("confirm")).sendKeys(cpwd);
	
	driver.switchTo().parentFrame();
	
	WebElement submitFrame = driver.findElement(By.xpath("(//h2/..//iframe)[4]"));
	driver.switchTo().frame(submitFrame);
	driver.findElement(By.xpath("//button[@type='submit']")).click();
}
}

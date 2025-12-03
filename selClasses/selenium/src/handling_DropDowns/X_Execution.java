package handling_DropDowns;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class X_Execution {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get("https://x.com/");
	driver.findElement(By.xpath("//span[text()='Create account']")).click();
	driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Selenium");
	driver.findElement(By.xpath("//input[@type='email']")).sendKeys("Selenium@gmail.com");
	WebElement month = driver.findElement(By.xpath("//select[@aria-labelledby='SELECTOR_1_LABEL']"));
	Select month_sel=new Select(month);
	month_sel.selectByVisibleText("September");
	
	WebElement day = driver.findElement(By.xpath("//select[@aria-labelledby='SELECTOR_2_LABEL']"));
	Select day_sel=new Select(day);
	day_sel.selectByValue("7");
	
	WebElement year=driver.findElement(By.xpath("//select[@aria-labelledby='SELECTOR_3_LABEL']"));
	Select year_sel=new Select(year);
	year_sel.selectByVisibleText("2004");
	
	
	
}
}

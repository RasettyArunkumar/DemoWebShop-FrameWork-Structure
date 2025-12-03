package locators_Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_02 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.partialLinkText("Log")).click();
		driver.findElement(By.className("email")).sendKeys("xyz@gmail.com");
		driver.findElement(By.className("password")).sendKeys("123456");
		driver.findElement(By.cssSelector("input[value='Log in']")).click();
	    String text = driver.findElement(By.cssSelector("div[class='validation-summary-errors']")).getText();
        System.out.println(text);
        driver.close();
	}

}

package xpath;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByAttribute {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		//driver.findElement(By.xpath("//input[@value='Search store']")).sendKeys("mobiles");
		//driver.findElement(By.xpath("//input[@value='Search']")).click();
		driver.findElement(By.xpath("//input[@id='pollanswers-2']")).click();
		driver.findElement(By.xpath("//input[@value='Vote']")).click();
		String text = driver.findElement(By.xpath("(//span[@class=\"please-wait\"])[2]")).getText();
		System.out.println(text);
		driver.close();
	}

}

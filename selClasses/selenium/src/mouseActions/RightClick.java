package mouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demoapps.qspiders.com/ui/button/buttonRight?sublist=1");
		WebElement btn = driver.findElement(By.id("btn_a"));
		Actions a=new Actions(driver);
		a.contextClick(btn).perform();
		WebElement yes = driver.findElement(By.xpath("//div[text()='Yes']"));
		a.click(yes).perform();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Double Click']")).click();
		Thread.sleep(2000);
		WebElement btn2 = driver.findElement(By.xpath("//button[@id='btn_a']"));
		a.doubleClick(btn2).perform();

	}

}

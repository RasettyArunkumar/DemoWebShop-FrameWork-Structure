package webElementMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Click_Method {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		driver.switchTo().alert().accept();
		driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("mobiles",Keys.ENTER);
		//driver.findElement(By.xpath("//input[@value='Search']")).submit();
		driver.navigate().back();
		driver.findElement(By.xpath("//input[@id='small-searchterms']")).clear();
		driver.findElement(By.xpath("//label[contains(text(),'Good')]/..//input[@type='radio']")).click();
		driver.findElement(By.xpath("//input[@value='Vote']")).click();
		String text = driver.findElement(By.xpath("//div[contains(text(),'Only registered')]")).getText();
		System.out.println("text of vote button: "+text);
		System.out.println(driver.findElement(By.cssSelector("img[alt*='Laptop']")).isDisplayed());
		driver.close();
	}

}

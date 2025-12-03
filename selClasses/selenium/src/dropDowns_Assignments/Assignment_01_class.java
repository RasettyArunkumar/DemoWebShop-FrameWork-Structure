package dropDowns_Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment_01_class {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		WebElement c_Code = driver.findElement(By.id("country_code"));
		Select c_Sel = new Select(c_Code);
		Thread.sleep(2000);
		c_Sel.selectByValue("+14");

		WebElement ph = driver.findElement(By.id("phone"));
		ph.sendKeys("9999999999");
		Thread.sleep(2000);

		driver.findElement(By.id("male")).click();

		WebElement ctry = driver.findElement(By.id("select3"));
		Select ctry_sel = new Select(ctry);
		ctry_sel.selectByValue("India");
		Thread.sleep(2000);

		WebElement state = driver.findElement(By.id("select5"));
		Select state_sel = new Select(state);
		state_sel.selectByVisibleText("Rajasthan");
		Thread.sleep(2000);

		WebElement city = driver.findElement(By.xpath("//label[text()='City']/..//select"));
		Select city_sel = new Select(city);
		city_sel.selectByIndex(7);
		Thread.sleep(2000);

		WebElement shoe = driver.findElement(By.id("select7"));
		Select shoe_sel = new Select(shoe);
		shoe_sel.selectByValue("3");
		Thread.sleep(2000);

		driver.findElement(By.id("continuebtn")).submit();

	}

}

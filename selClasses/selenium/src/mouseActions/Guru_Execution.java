package mouseActions;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Guru_Execution {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		WebElement right = driver.findElement(By.xpath("//span[contains(text(),'right click')]"));
		WebElement copy = driver.findElement(By.xpath("//span[text()='Copy']"));
		Actions a = new Actions(driver);
		a.contextClick(right).moveToElement(copy).click().perform();

		Alert ale = driver.switchTo().alert();
		System.out.println(ale.getText());
		ale.accept();

	}

}

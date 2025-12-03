package mocks;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Mock_02 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://www.amazon.in/");
		//div[contains(@id,'CardInstance8LqGiOJK1l-DjhtFUjws2w')]//span[contains(@class,'a-size-small a-color-base truncate-2line')]
		List<WebElement> elements = driver.findElements(By.xpath(
				"//h2[contains(text(),'Revamp your home in style')]/../..//span[contains(@class,'a-color-base')]"));
		for (WebElement element : elements) {
			System.out.println(element.getText());
		}
		driver.close();

	}

}

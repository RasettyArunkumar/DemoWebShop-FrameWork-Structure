package ownMethods;

import java.time.Duration;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Prac {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("file:///C:/Users/HP/Desktop/month.html");
		WebElement ele = driver.findElement(By.id("year"));
		Select sel = new Select(ele);
		sel.selectByIndex(0);
		sel.selectByValue("2");
		sel.selectByVisibleText("2024");
		List<WebElement> all = sel.getAllSelectedOptions();
		for(WebElement one:all) {
			System.out.println(one.getText());
		}
		WebElement first = sel.getFirstSelectedOption();
		System.out.println(first.getText());
		sel.deselectByValue("2");

	}
}

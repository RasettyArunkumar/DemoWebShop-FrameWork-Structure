package ownMethods;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Swap3 {
public static void swapFirstAndLastWin(WebDriver driver) {
Set<String> allIds = driver.getWindowHandles();
List<String> listIds=new ArrayList<String>(allIds);
String firstWin = listIds.get(1);
String middleWin = listIds.get(2);
String lastWin=listIds.get(listIds.size()-1);
driver.switchTo().window(firstWin);
Point firstPos = driver.manage().window().getPosition();
driver.switchTo().window(lastWin);
Point lastPos = driver.manage().window().getPosition();
driver.manage().window().setPosition(firstPos);
driver.switchTo().window(firstWin);
driver.manage().window().setPosition(lastPos);
driver.switchTo().window(middleWin);
}
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get("https://shoppersstack.com/products_page/27");
		
		driver.findElement(By.id("compare")).click();
		Swap3.swapFirstAndLastWin(driver);
	}

}

package dropDowns_Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment_01 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//a[contains(@class,'block w-[100%] h-full')]")).click();
		
		WebElement drp = driver.findElement(By.xpath("//section[contains(text(),'Drop')]"));
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)", drp);
		drp.click();
		
		driver.findElement(By.xpath("//a[contains(text(),'Multi')]")).click();
		WebElement multi = driver.findElement(By.id("select-multiple-native"));
		
		Select sel=new Select(multi);
		
		int size=sel.getOptions().size();
		
		for(int i=0;i<size;i++) {
			
			sel.selectByIndex(i);
		}
	
		for(int i=size-1;i>=0;i--) {
			
			sel.deselectByIndex(i);
		}

	}

}

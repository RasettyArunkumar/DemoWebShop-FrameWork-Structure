package assignments;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_06 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://shoppersstack.com/products_page/27");
		
		driver.findElement(By.id("compare")).click();
		
		Set<String> windowids = driver.getWindowHandles();
		for(String id:windowids) {
			driver.switchTo().window(id);
			String url = driver.getCurrentUrl();
			if(url.contains("ebay")) {
				Point coOrdinates = driver.manage().window().getPosition();
				int x=coOrdinates.getX();
				int y=coOrdinates.getY();
				System.out.println("coordinates of flipkart: "+coOrdinates);
				
				System.out.println("X-Coordinate: "+x);
				System.out.println("Y-Coordinate: "+y);
			}else if(url.contains("amazon")) {
				Dimension size = driver.manage().window().getSize();
				
				System.out.println("Size Amazon window: "+size);
				System.out.println("Width: "+size.getWidth());
				System.out.println("Height: "+size.getHeight());
			}
		}
		driver.quit();
		

	}

}

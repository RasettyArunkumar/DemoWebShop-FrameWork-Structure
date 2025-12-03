package manageMethod;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetPositionMethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		Point po = driver.manage().window().getPosition();
		System.out.println(po);
		System.out.println(po.getX());
		System.out.println(po.getY());
		Thread.sleep(3000);
		driver.quit();
	}

}

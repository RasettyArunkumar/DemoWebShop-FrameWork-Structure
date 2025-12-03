package assignments;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_05 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.redbus.in/");
		String title = driver.getTitle();
		System.out.println(title);
		if(title.equals("Bus Booking Online and Train Tickets at Lowest Price - redBus")) {
			System.out.println("launched successfully");
		}
		else {
			System.out.println("failed to launch");
		}
		Dimension size = driver.manage().window().getSize();
		System.out.println("size of an Webpage: "+size);
		System.out.println("Height of an webpage: "+size.getHeight());
		System.out.println("width of an webpage: "+size.getWidth());
		Thread.sleep(5000);
		driver.manage().window().setPosition(new Point(350,450));
		Thread.sleep(5000);
		driver.manage().window().setSize(new Dimension(650, 350));
		Thread.sleep(5000);
		driver.navigate().back();
		Thread.sleep(5000);
		driver.navigate().forward();
		Thread.sleep(5000);
		driver.navigate().refresh();
		Thread.sleep(5000);
		String url = driver.getCurrentUrl();
		System.out.println("URL: "+url);
		Thread.sleep(5000);
		driver.quit();

	}

}

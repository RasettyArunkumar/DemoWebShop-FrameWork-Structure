package assignments;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_03 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		String title=driver.getTitle();
		System.out.println(title);
		if(title.equalsIgnoreCase("instagram")) {
			System.out.println("launched successfully");
		}
		else {
			System.out.println("failed to launch");
		}
		String url=driver.getCurrentUrl();
		System.out.println(url);
		Thread.sleep(3000);
		driver.close();

	}

}

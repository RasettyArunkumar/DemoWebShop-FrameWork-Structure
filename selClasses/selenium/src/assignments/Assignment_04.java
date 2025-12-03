package assignments;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_04 {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.makemytrip.com/");
	String title=driver.getTitle();
	System.out.println(title);
	if(title.equals("MakeMyTrip - #1 Travel Website 50% OFF on Hotels, Flights & Holiday")) {
		System.out.println("launched successfully");
	}
	else {
		System.out.println("failed to launch");
	}
	String srcCode=driver.getPageSource();
	System.out.println();
	System.out.println();
	System.out.println("souce code");
//	System.out.println(srcCode);
	Thread.sleep(10000);
	driver.quit();
	}

}

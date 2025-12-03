package assignments;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.firefox.FirefoxDriver;

public class Assignment_01 {

	public static void main(String[] args) {
		WebDriver driver = new FirefoxDriver();
		driver.get("https://www.redbus.in/");
		String title=driver.getTitle();
		System.out.println(title);
		if(title.equals("Bus Booking Online and Train Tickets at Lowest Price - redBus")) {
			System.out.println("launched successfully");
		}
		else{
			System.out.println("failed to launch");
		}
		String url= driver.getCurrentUrl();
		System.out.println(url);
		String source=driver.getPageSource();
		System.out.println(source);
	}

}

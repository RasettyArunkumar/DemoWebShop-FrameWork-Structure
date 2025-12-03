package popups;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Headless {

	public static void main(String[] args) {
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--headless");

		WebDriver driver = new ChromeDriver(opt);

		driver.get("https://www.amazon.in/");
		System.out.println(driver.getTitle());

	}

}

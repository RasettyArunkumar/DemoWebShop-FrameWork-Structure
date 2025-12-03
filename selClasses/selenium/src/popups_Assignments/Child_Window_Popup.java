package popups_Assignments;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Child_Window_Popup {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions opt = new ChromeOptions();
		opt.setExperimentalOption("excludeSwitches", new String[] { "enable-automation" });

		WebDriver driver = new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://www.myntra.com/");
		WebElement men = driver.findElement(By.xpath("//a[text()='Men' and @data-index='0']"));
		Actions act = new Actions(driver);
		act.moveToElement(men).perform();
		WebElement coats = driver.findElement(By.xpath("//a[text()='Blazers & Coats']"));
		Thread.sleep(2000);
		act.click(coats).perform();
		Thread.sleep(2000);

		String parentId = driver.getWindowHandle();

		driver.findElement(By.xpath("//h4[text()='Tailored Fit Casual Blazers']")).click();
		Thread.sleep(2000);

		Set<String> allIds = driver.getWindowHandles();
		for (String id : allIds) {
			driver.switchTo().window(id);
			if (!id.equals(parentId)) {
				break;
			}

		}

		driver.findElement(By.cssSelector("p[class*='size-buttons-unified-size']")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("div[class*='pdp-add-to-bag']")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("span[class*='desktop-iconBag']")).click();
		Thread.sleep(1000);
		Set<String> addToBag = driver.getWindowHandles();
		for (String ids : addToBag) {
			driver.switchTo().window(ids);
			String title = driver.getTitle();
			if (title.contains("SHOPPING BAG")) {
				break;
			}
		}
		driver.findElement(By.xpath("//div[text()='PLACE ORDER']")).click();
		Thread.sleep(1000);
		WebElement textField = driver.findElement(By.cssSelector("span[class*='placeholderAlternative']"));
		System.out.println("Textfield text: " + textField.getText());

	}

}

package manageMethod;



import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SetSizeMethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
	
		driver.manage().window().setSize(new Dimension(600,700));
		Thread.sleep(5000);
		driver.quit();

	}

}

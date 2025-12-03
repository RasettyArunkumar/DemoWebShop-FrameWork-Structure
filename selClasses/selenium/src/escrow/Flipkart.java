package escrow;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Flipkart {
	public static void main(String[] args)  {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// step 1
		driver.get("https://www.flipkart.com/");

		// step 2

		try {
		    driver.findElement(By.xpath("//span[text()='✕']")).click();
		    System.out.println("Popup is closed");
		} catch (Exception e) {
		    System.out.println("Popup not appeared");
		}

	// step 3

	driver.findElement(By.name("q")).sendKeys("Bluetooth speakers",Keys.ENTER);

	// step 4


	driver.findElement(By.xpath("//div[text()='Brand']")).click();
	
	WebElement boatCheckBox = driver.findElement(By.xpath("//div[text()='boAt']/preceding-sibling::input"));
	JavascriptExecutor js=(JavascriptExecutor) driver;
	js.executeScript("arguments[0].click()", boatCheckBox);
	
	WebElement ratingCBX = driver.findElement(By.xpath("//div[contains(text(),'4★ & above')]/preceding-sibling::input"));
	js.executeScript("arguments[0].click()", ratingCBX);
	
	//step 5
	WebElement highToLow = driver.findElement(By.xpath("//div[contains(text(),'Price -- Low to High')]"));
	
	Actions act =new Actions(driver);
	act.scrollToElement(highToLow).click().perform();
	
	
	//step 6
	driver.findElement(By.xpath("//div[contains(text(),'Raging Black')]/preceding-sibling::a[contains(text(),'boAt Stone 190 Pro')]")).click();
	
	//step 6.1
	String parentId = driver.getWindowHandle();
	Set<String> allIds = driver.getWindowHandles();
	
	for(String id:allIds) {
		driver.switchTo().window(id);
		if(!id.equals(parentId)) {
			break;
		}
	}
	
	//step 6.2
	
	WebElement offersSection = driver.findElement(By.cssSelector(".kXRMKo"));
	
	
	try {
	if(offersSection.isDisplayed()) {
		System.out.println("Offers Section is present");
	}else {
		System.out.println("Offers section is not present");
	}
	}
	catch(Exception e) {}
		
	
	
	
	driver.findElement(By.xpath("//span[text()='View 12 more offers']")).click();
	
	List<WebElement> offersDetails = driver.findElements(By.xpath("//div[contains(@class,'wOusDJ')]//li"));
	
	System.out.println("No of Offers Present: "+offersDetails.size()+"\n");
	for(WebElement detail:offersDetails) {
		System.out.println(detail.getText());
	}
	
	//scenario 1:product is available
	
	WebElement addToCart=driver.findElement(By.xpath("//button[text()='Add to cart']"));
	if(addToCart.isEnabled()) {
	driver.findElement(By.xpath("//a[contains(@href,'viewcart')]")).click();
	
	WebElement addToCartPage = driver.findElement(By.xpath("//span[contains(text(),'Place Order')]"));
	
	WebDriverWait myWait=new WebDriverWait(driver, Duration.ofSeconds(20));
	myWait.until(ExpectedConditions.elementToBeClickable(addToCartPage));
	
	TakesScreenshot ts=(TakesScreenshot) driver;
	File temp = ts.getScreenshotAs(OutputType.FILE);
	File dest=new File(System.getProperty("user.dir")+"/Screenshots/cart_result.png");
	try {
		FileHandler.copy(temp, dest);
	} catch (IOException e) {}
	}
	
	//Scenario 2: Product is Not Available
	else {
		System.out.println("Product Unavailable - could not be added to cart");
		
		
		//Scrolling to check whether the Add to Cart button is enabled or disable to take ScreenShot
		act.scrollByAmount(0, 500).perform();
		
		TakesScreenshot ts=(TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest=new File(System.getProperty("user.dir")+"/Screenshots/result.png");
		try {
			FileHandler.copy(temp, dest);
		} catch (IOException e) {}
	}
	driver.quit();

}}

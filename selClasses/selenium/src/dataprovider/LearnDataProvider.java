package dataprovider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LearnDataProvider {
	// <parameter name="Browser" value="chrome"/>
	@Test(dataProvider = "dp")
	@Parameters({"Browser"})
	public void testSearch(String datas) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		driver.get("https://www.amazon.in/");
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys(datas,Keys.ENTER);
	}
	
	
	
	
	
	@DataProvider(name="dp")
	static Object[] [] getData(){
		Object[] [] data= {
				{"mobile"},
				{"laptop"},
				{"t-shirt"},
				{"electronics"},
				{"shirts"},
				{"pant"},
				};
		
		return data;
	}
}

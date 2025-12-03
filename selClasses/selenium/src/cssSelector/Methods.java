package cssSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Methods {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		//driver.get("https://www.flipkart.com/");
		//tagname.classname value
        //driver.findElement(By.cssSelector("input.Pke_EE")).sendKeys("mobiles");
		
		//tagname[name='value']
		//driver.findElement(By.cssSelector("input[placeholder='Search for Products, Brands and More']")).sendKeys("mobiles");
		
		//tagname classname attritube
		//driver.findElement(By.cssSelector("input.Pke_EE[placeholder='Search for Products, Brands and More']")).sendKeys("mobiles");
		driver.get("");
		//tagname id
		driver.findElement(By.cssSelector("input#email")).sendKeys("arun@gmail.com");
		
	}

}

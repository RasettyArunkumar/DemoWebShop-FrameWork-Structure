package webElementMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verification_Methods {

	public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	driver.get("https://demowebshop.tricentis.com/");
	boolean res=driver.findElement(By.xpath("//img[@alt='Tricentis Demo Web Shop']")).isDisplayed();
	System.out.println("IsDisplayed: "+res);
	
	WebElement radio = driver.findElement(By.xpath("//label[text()='Good']/..//input[@type='radio']"));
	boolean res1=radio.isSelected();
	System.out.println("IsSelected: "+res1);
	
	radio.click();
	boolean res3=radio.isSelected();
	System.out.println("IsSelected: "+res3);
	
	boolean res2=driver.findElement(By.xpath("//input[@value='Vote']")).isEnabled();
	System.out.println("IsEnabled: "+res2);
	
	driver.close();
	}

}

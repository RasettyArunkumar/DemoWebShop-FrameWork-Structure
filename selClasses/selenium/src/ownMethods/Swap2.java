package ownMethods;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import net.bytebuddy.implementation.bytecode.ByteCodeAppender.Size;

public class Swap2 {

	public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.manage().window().maximize();
	driver.get("https://shoppersstack.com/products_page/27");
	String parentId = driver.getWindowHandle();
	driver.findElement(By.id("compare")).click();
    Set<String> childIds = driver.getWindowHandles();
    List<String> listIds=new ArrayList<String>(childIds);
    
    for(String id:childIds) {
    	
    	if(!id.equals(parentId)) {
    		
    		String firstWindow = listIds.get(1);
    	    String lastWindow = listIds.get(listIds.size()-1);
    		driver.switchTo().window(firstWindow);
    		Point position1 = driver.manage().window().getPosition();
    		driver.switchTo().window(lastWindow);
    	  Point position2 = driver.manage().window().getPosition();
    	  driver.manage().window().setPosition(position1);
    	  driver.switchTo().window(firstWindow);
    	  driver.manage().window().setPosition(position2);
    	}
    }
	

	}
	

}

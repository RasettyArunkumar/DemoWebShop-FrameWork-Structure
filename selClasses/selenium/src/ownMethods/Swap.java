package ownMethods;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.*;

public class Swap{
	public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        driver.get("https://shoppersstack.com/products_page/27");
       
        driver.findElement(By.id("compare")).click();
        Set<String> handles = driver.getWindowHandles();
        String parentId=driver.getWindowHandle();
        List<String> windows = new ArrayList<>(handles);
        for(String id:windows) {
       
        if(!id.equals(parentId)) {
        
        String firstChild = windows.get(1);
        String lastChild  = windows.get(windows.size() - 1);

        
        driver.switchTo().window(firstChild);
        Point firstPos = driver.manage().window().getPosition();

      
        driver.switchTo().window(lastChild);
        Point lastPos = driver.manage().window().getPosition();

       
        driver.manage().window().setPosition(firstPos);

        driver.switchTo().window(firstChild);
        driver.manage().window().setPosition(lastPos);
        }
    

}

}
}
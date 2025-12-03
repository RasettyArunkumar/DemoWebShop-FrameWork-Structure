package ownMethods;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class Switch1 {
public void switchto(WebDriver driver,String url) {
	
	Set<String> childIds = driver.getWindowHandles();
	for(String id:childIds) {
		driver.switchTo().window(id);
	String cuUrl = driver.getCurrentUrl();
	if(cuUrl.contains(url)) {
	String title = driver.getTitle();
	System.out.println(title);
		break;
	}
	}
}
}

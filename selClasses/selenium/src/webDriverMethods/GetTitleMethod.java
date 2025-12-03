package webDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTitleMethod {
public static void main(String[] args) {
	WebDriver driver= new ChromeDriver();
//	driver.get("https://www.flipkart.com/");
//	String title = driver.getTitle();
//	System.out.println(title);
//	if(title.equals("Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!")) {
//		System.out.println("successfull");
//	}else
//		System.out.println("failed");
//	driver.close();
	driver.get("https://www.facebook.com/");
String title=driver.getTitle();
System.out.println(title);
if(title.equals("Facebook – log in or sign up")) {
	System.out.println("success");
	
}else {
	System.out.println("fail");
}
	driver.close();
}
}

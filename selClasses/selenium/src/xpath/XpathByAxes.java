package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByAxes {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/HP/Desktop/movietable.html");
		String collection = driver.findElement(By.xpath("//td[text()='salaar']/following-sibling::td[2]")).getText();
           System.out.println("Collection of kantara: "+collection);
        String  position= driver.findElement(By.xpath("//td[text()='kGF']/preceding-sibling::td")).getText();
           System.out.println("position of KGF: "+position);
           driver.close();
	}

}

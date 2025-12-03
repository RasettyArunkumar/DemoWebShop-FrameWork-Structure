package webElement_Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_03 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://petdiseasealerts.org/");
		WebElement signUpBtn = driver
				.findElement(By.xpath("//a[contains(@class,'button compact yellow')]/..//a[text()='Sign up']"));
		boolean res = signUpBtn.isEnabled();
		System.out.println("Sign up button is Enabled in Home page: " + res);
		signUpBtn.click();

		WebElement sign = driver.findElement(By.xpath("//button[@value='Register']"));
		boolean signBtn = sign.isEnabled();
		System.out.println("Signup btn is Enabled in SignUp page: " + signBtn);

		WebElement checkBox = driver.findElement(By.xpath("//input[@id='accept-tou']"));
		boolean check = checkBox.isSelected();
		System.out.println("checkBox is selected in SignUp page: " + check);
		
		Thread.sleep(2000);
		checkBox.click();
		boolean check2 = checkBox.isSelected();
		System.out.println("checkBox is selected in SignUp page: " + check2);

		boolean signBtn2 = sign.isEnabled();
		System.out.println("Signup btn is Enabled in SignUp page: " + signBtn2);
		
		driver.close();

	}

}

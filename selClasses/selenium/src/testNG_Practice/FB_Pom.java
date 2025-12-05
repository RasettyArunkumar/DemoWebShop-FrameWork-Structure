package testNG_Practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FB_Pom {
	@FindBy(id="email")
	private WebElement emailTBX;
	
	@FindBy(id="pass")
	private WebElement passTBX;
	
	
	@FindBy(name="login")
	private WebElement loginBtn;
	
	public FB_Pom(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void enterLoginData(String email,String pass) {
		emailTBX.sendKeys(email);
		passTBX.sendKeys(pass);
		loginBtn.click();
	}


}

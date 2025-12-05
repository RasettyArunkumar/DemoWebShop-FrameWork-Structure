package object_Repository;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.FileUtility;

public class LoginPage {
@FindBy(id = "Email")
private WebElement emailTBX;

@FindBy(id = "Password")
private WebElement passwordTBX;

@FindBy(id = "RememberMe")
private WebElement RememberMeCBX;

@FindBy(css = "a[href$='recovery']")
private WebElement forgerPwdLink;

@FindBy(css = "input[class|='button-1 login-button']")
private WebElement loginBtn;

public LoginPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public void enterLoginData() throws IOException {
	FileUtility futil=new FileUtility();
	
	emailTBX.sendKeys(futil.getDataFromProperty("un"));
	passwordTBX.sendKeys(futil.getDataFromProperty("pwd"));
	loginBtn.click();	
}
}

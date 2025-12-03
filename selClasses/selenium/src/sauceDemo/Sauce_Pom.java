package sauceDemo;

import java.awt.print.PageFormat;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Sauce_Pom {
@FindBy (id="user-name")
private WebElement userName;

@FindBy (id="password")
private WebElement pwd;

@FindBy (id="login-button")
private WebElement loginBtn;

@FindBy(id = "react-burger-menu-btn")
private WebElement menu;

@FindBy(id="logout_sidebar_link")
private WebElement logout;



public Sauce_Pom(WebDriver driver) {
PageFactory.initElements(driver, this);
}


public WebElement getUserName() {
	return userName;
}


public WebElement getPwd() {
	return pwd;
}


public WebElement getLoginBtn() {
	return loginBtn;
}


public WebElement getMenu() {
	return menu;
}


public WebElement getLogout() {
	return logout;
}

}

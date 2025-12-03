package pom_Assignments;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShopifyPom {

	@FindBy(id = "customer_register_link")
	private WebElement signUP;
	
	@FindBy(xpath = "//label[text()='First Name']/following-sibling::input")
	private WebElement pfname;
	
	@FindBy(xpath= "//label[text()='Last Name']/following-sibling::input")
	private WebElement plname;
	
	@FindBy(xpath = "//label[text()='Email Address']/following-sibling::input")
	private WebElement pemail;
	
	@FindBy(xpath = "//label[text()='Password']/following-sibling::input")
	private WebElement ppwd;
	
	
	
	
	public ShopifyPom(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	
	public WebElement getSignUp() {
		return signUP;
	}
	
	
	public WebElement getPfname() {
		return pfname;
	}
	
	public WebElement getPlname() {
		return plname;
	}
	
	public WebElement getPemail() {
		return pemail;
	}
	
	public WebElement getPpwd() {
		return ppwd;
	}

}

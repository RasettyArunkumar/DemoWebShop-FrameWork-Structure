package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DemoWelcomePage {

	public DemoWelcomePage(WebDriver driver) {

		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "small-searchterms")
	private WebElement search;

	@FindBy(xpath = "//a[text()='Register']")
	private WebElement register;

	@FindBy(id = "FirstName")
	private WebElement fname;

	@FindBy(id = "LastName")
	private WebElement lname;

	public WebElement getSearch() {
		return search;
	}

	public WebElement getRegister() {
		return register;
	}

	public WebElement getFname() {
		return fname;
	}

	public WebElement getLname() {
		return lname;
	}

}

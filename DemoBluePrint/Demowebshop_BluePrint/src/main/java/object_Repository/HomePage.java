package object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
@FindBy(partialLinkText = "Log out")
private WebElement logOutLink;

public HomePage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public void clickLogOutLink() {
	logOutLink.click();
}
}

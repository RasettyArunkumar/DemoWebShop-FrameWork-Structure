package object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashBoardPage {
@FindBy(partialLinkText = "Log in")
private WebElement logInLink;

public DashBoardPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public void clickLoginLink() {
	logInLink.click();
}
}

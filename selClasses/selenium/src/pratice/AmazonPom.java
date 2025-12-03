package pratice;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AmazonPom {

	public AmazonPom(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//h2[contains(text(),'Revamp your home in style')]/../..//div[contains(@class,'fluidQuadImageLabelBody')]//img")
	private List<WebElement> images;

	public List<WebElement> getImages() {
		return images;
	}

}

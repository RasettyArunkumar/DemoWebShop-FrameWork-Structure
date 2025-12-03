package globalSQA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Global_Pom {

	@FindBy(xpath = "//iframe[contains(@src,'photo-manager.html')]")
	private WebElement frame1;
	
	@FindBy(xpath = "//img[contains(@alt,'The peaks of High Tatras')]")
	private WebElement img1;
	
	@FindBy(xpath = "//img[contains(@alt,' Green mountain lake')]")
	private WebElement img2;
	
	@FindBy(xpath = "//div[contains(@class,'ui-state-default ui-droppable')]")
	private WebElement trash;
	
	@FindBy(xpath  = "//a[text()='CheatSheets']")
	private WebElement cheatSheet;
	
	@FindBy(partialLinkText = "SQL Cheat Sheet")
	private WebElement sqlCheatSheet;
	
	
	
	@FindBy(xpath = "(//div[contains(@class,'wp-block-jetpack-slideshow aligncenter')])[2]")
	private WebElement sqlJoins;
	
	public Global_Pom(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	
	public WebElement getFrame1() {
		return frame1;
	}
	
	public WebElement getImg1() {
		return img1;
	}
	
	public WebElement getImg2() {
		return img2;
	}
	
	public WebElement getTrash() {
		return trash;
	}
	
	public WebElement getCheetSheet() {
		return cheatSheet;
	}
	
	public WebElement getSqlCheatSheet() {
		return sqlCheatSheet;
	}
	
	
	public WebElement getSqlJoins() {
		return sqlJoins;
	}
}

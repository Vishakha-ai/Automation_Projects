package PomClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	
	public Login(WebDriver driver) {
		PageFactory.initElements(driver , this);
	}
	@FindBy(name = "username")
	private WebElement un;
	@FindBy(name = "password")
	private WebElement pass;
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement log;
	
	public WebElement getUn() {
		return un;
	}
	public WebElement getPass() {
		return pass;
	}
	public WebElement getLog() {
		return log;
	}

}

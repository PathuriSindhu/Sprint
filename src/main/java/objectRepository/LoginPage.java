package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver ;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	    // To click on LoginLink 
	@FindBy(partialLinkText="Login / Signup") private WebElement Loginlink;
	@FindBy(partialLinkText="Login") private WebElement login;
	@FindBy(xpath="//input[@placeholder='Mobile Number / Email ID']") private WebElement Mobile;
	@FindBy(xpath="//input[@placeholder='Password']") private WebElement Password;
	@FindBy(id="login") private WebElement Click;
	  // To click on FindDoctors Link
	@FindBy(xpath="//div[text()='Find Doctors']") private WebElement findDoctor;
	
	public WebElement getFindDoctor() {
		return findDoctor;
	}
	public WebElement getClick() {
		return Click;
	}
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getLoginlink() {
		return Loginlink;
	}
	public WebElement getLogin() {
		return login;
	}

	public WebElement getMobile() {
		return Mobile;
	}
	public WebElement getPassword() {
		return Password;
	}
}

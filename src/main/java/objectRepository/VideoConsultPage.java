package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VideoConsultPage {
	WebDriver driver;
	public VideoConsultPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
           //To Click on Consult Now Button
	  @FindBy(partialLinkText="Consult Now") private WebElement consult;
	  @FindBy(id="detailed-description") private WebElement text;
	  @FindBy(xpath="//*[@id=\"container\"]/div/div/div/section/section/div/div/div/div/form/div/div/div[2]/button") private WebElement continuebutton;
	  @FindBy(xpath="//*[@id=\"container\"]/div/div/div/section/section/div/div[1]/div/div/div[2]/button/span[1]") private WebElement pay;
	  @FindBy(xpath="//*[@id=\"payment-options\"]/div[2]/div[5]") private WebElement upiMethod; 
	  @FindBy(id="googlepay-vpa") private WebElement upiID;
	  @FindBy(id="googlepay-vpa-handle-selectized") private WebElement Bank;
	  @FindBy(xpath="//div[text()='oksbi']") private WebElement selectbank;
	  @FindBy(xpath="(//span[text()='Invalid VPA'])[2]") private WebElement invaliddetails;
	  
	public WebElement getUpiMethod() {
			return upiMethod;
		}
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getConsult() {
		return consult;
	}
	public WebElement getContinuebutton() {
		return continuebutton;
	}
	public WebElement getPay() {
		return pay;
	}
	public WebElement getUpiID() {
		return upiID;
	}
	public WebElement getBank() {
		return Bank;
	}
	public WebElement getSelectbank() {
		return selectbank;
	}
	public WebElement getText() {
		return text;
	}
	public WebElement getInvaliddetails() {
		return invaliddetails;
	}
}